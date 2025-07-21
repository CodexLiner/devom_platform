package com.devom.utils.flow

import com.devom.utils.cachepolicy.CachePolicy
import com.devom.utils.network.ResponseResult
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlin.coroutines.cancellation.CancellationException

fun <T> apiFlow(call: suspend () -> Flow<ResponseResult<T>>): Flow<ResponseResult<T>> = flow {
    emit(ResponseResult.Loading)
    try {
        emitAll(call())
    } catch (e: Exception) {
        emit(ResponseResult.Error(e.message ?: "Unknown error", -1))
    }
}.flowOn(Dispatchers.IO)

inline fun <T> runSafe(
    crossinline block: suspend () -> Flow<ResponseResult<T>>,
): Flow<ResponseResult<T>> = flow {
    try {
        block().collect { emit(it) }
    } catch (e: Exception) {
        when (e) {
            is SocketTimeoutException,
            is HttpRequestTimeoutException,
            is UnresolvedAddressException -> {
                emit(ResponseResult.NetworkError)
            }
        }
    }
}.flowOn(Dispatchers.IO)


inline fun <T> cacheAwareFlow(
    cachePolicy: CachePolicy,
    crossinline fetchCache: suspend () -> Flow<ResponseResult<T>>,
    crossinline saveCache: suspend (T) -> Unit = {},
    crossinline fetchNetwork: suspend () -> Flow<ResponseResult<T>>,
): Flow<ResponseResult<T>> = flow {

    // --- Emit loading initially ---
    emit(ResponseResult.Loading)

    when (cachePolicy) {
        CachePolicy.CacheOnly -> emitAll(fetchCache())

        CachePolicy.NetworkOnly -> fetchNetwork().collect { result ->
            emit(result)
            if (result is ResponseResult.Success) saveCache(result.data)
        }


        CachePolicy.CacheFirst -> {
            var cacheSucceeded = false
            var cacheEmittedAny = false

            fetchCache().collect { result ->
                cacheEmittedAny = true
                emit(result)
                if (result is ResponseResult.Success) {
                    cacheSucceeded = true
                }
            }

            if (!cacheSucceeded) {
                fetchNetwork().collect { result ->
                    emit(result)
                    if (result is ResponseResult.Success) saveCache(result.data)
                }
            } else if (!cacheEmittedAny) {
                fetchNetwork().collect { result ->
                    emit(result)
                    if (result is ResponseResult.Success) saveCache(result.data)
                }
            }
        }


        CachePolicy.NetworkFirst -> {
            var networkFailed = false
            fetchNetwork().collect { result ->
                emit(result)
                if (result is ResponseResult.Success) {
                    saveCache(result.data)
                } else if (result is ResponseResult.Error) {
                    networkFailed = true
                }
            }

            if (networkFailed) {
                emitAll(fetchCache())
            }
        }

        CachePolicy.CacheAndNetwork -> {
            fetchCache().collect { emit(it) }
            fetchNetwork().collect { result ->
                emit(result)
                if (result is ResponseResult.Success) saveCache(result.data)
            }
        }
    }
}.flowOn(Dispatchers.IO)
