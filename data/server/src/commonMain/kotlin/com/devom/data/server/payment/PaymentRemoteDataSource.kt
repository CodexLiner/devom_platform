package com.devom.data.server.payment

import com.devom.data.server.endpoints.PaymentEndpoints
import com.devom.models.payment.AddWalletBalanceRequest
import com.devom.models.payment.GetWalletBalanceResponse
import com.devom.models.payment.GetWalletTransactionsResponse
import com.devom.models.payment.RazorpayOrderRequest
import com.devom.models.payment.RazorpayOrderResponse
import com.devom.models.payment.UserBankDetails
import com.devom.models.payment.VerifyTransactionRequest
import com.devom.models.payment.VerifyTransactionResponse
import com.devom.models.payment.WithdrawInput
import com.devom.models.payment.WithdrawResponse
import com.devom.network.NetworkClient
import com.devom.network.utils.toMap
import com.devom.network.utils.toResponseResult
import com.devom.utils.flow.runSafe
import com.devom.utils.network.ResponseResult
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpHeaders.ContentDisposition
import io.ktor.http.HttpHeaders.ContentType
import kotlinx.coroutines.flow.Flow

interface PaymentRemoteDataSource {
    suspend fun withDrawMoney(input: WithdrawInput): Flow<ResponseResult<WithdrawResponse>>
    suspend fun getWalletBalance(userId: String): Flow<ResponseResult<GetWalletBalanceResponse>>
    suspend fun getTransactions(userId: String): Flow<ResponseResult<GetWalletTransactionsResponse>>
    suspend fun addBankAccount(input: UserBankDetails): Flow<ResponseResult<String>>
    suspend fun getBankDetails(userId: String): Flow<ResponseResult<UserBankDetails>>
    suspend fun createOrder(input: RazorpayOrderRequest): Flow<ResponseResult<RazorpayOrderResponse>>
    suspend fun verifyTransaction(inout: VerifyTransactionRequest): Flow<ResponseResult<VerifyTransactionResponse>>

    suspend fun addWalletBalance(request: AddWalletBalanceRequest): Flow<ResponseResult<String>>
}

class PaymentRemoteDataSourceImpl : PaymentRemoteDataSource {
    private val ktorClient = NetworkClient.ktorClient
    override suspend fun withDrawMoney(input: WithdrawInput): Flow<ResponseResult<WithdrawResponse>>  =
        runSafe {
            ktorClient.put (PaymentEndpoints.Withdraw) {
                setBody(input)
            }.toResponseResult()
        }

    override suspend fun getWalletBalance(userId: String): Flow<ResponseResult<GetWalletBalanceResponse>> =
        runSafe {
            ktorClient.get(PaymentEndpoints.GetWalletBalance.plus("/$userId")).toResponseResult()
        }

    override suspend fun getTransactions(userId: String): Flow<ResponseResult<GetWalletTransactionsResponse>> =
        runSafe {
            ktorClient.get(PaymentEndpoints.GetTransactions.plus("/$userId")).toResponseResult()
        }

    override suspend fun addBankAccount(input: UserBankDetails): Flow<ResponseResult<String>> =
        runSafe {
            ktorClient.post(PaymentEndpoints.AddBankAccount) {
                setBody(
                    MultiPartFormDataContent(
                    formData {
                        input.toMap().entries.map {
                            if (it.value.isNotBlank() && it.value::class != ByteArray::class) append(
                                it.key, it.value
                            )
                        }
                        append("image", input.file, Headers.build {
                            append(ContentType, "image/jpg")
                            append(ContentDisposition, "filename=\"${input.bankName.plus(".jpg")}\"")
                        })
                    })

                )
            }.toResponseResult()
        }

    override suspend fun getBankDetails(userId: String): Flow<ResponseResult<UserBankDetails>> =
        runSafe {
            ktorClient.get(PaymentEndpoints.AddBankAccount.plus("/$userId")).toResponseResult()
        }

    override suspend fun createOrder(input: RazorpayOrderRequest): Flow<ResponseResult<RazorpayOrderResponse>> =
        runSafe {
            ktorClient.post(PaymentEndpoints.CreateOrder) {
                setBody(input)
            }.toResponseResult()
        }

    override suspend fun verifyTransaction(inout: VerifyTransactionRequest): Flow<ResponseResult<VerifyTransactionResponse>> =
        runSafe {
            ktorClient.put(PaymentEndpoints.VerifyTransaction) {
                setBody(inout)
            }.toResponseResult()
        }

    override suspend fun addWalletBalance(request: AddWalletBalanceRequest): Flow<ResponseResult<String>> =
        runSafe {
            ktorClient.post(PaymentEndpoints.AddBalance) {
                setBody(request)
            }.toResponseResult()
        }
}
