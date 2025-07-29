package com.devom.data.repository.panditslots

import com.devom.utils.cachepolicy.CachePolicy
import com.devom.data.cache.panditslots.PanditSlotsLocalDataSource
import com.devom.data.cache.panditslots.PanditSlotsLocalDataSourceImpl
import com.devom.data.server.panditslots.PanditSlotsRemoteDataSource
import com.devom.data.server.panditslots.PanditSlotsRemoteDataSourceImpl
import com.devom.models.payment.WithdrawInput
import com.devom.models.slots.BookPanditSlotInput
import com.devom.models.slots.BookPanditSlotResponse
import com.devom.models.slots.CancelBookingInput
import com.devom.models.slots.CreatePanditSlotInput
import com.devom.models.slots.GetAllPanditByPoojaIdResponse
import com.devom.models.slots.GetAvailableSlotsResponse
import com.devom.models.slots.GetBookingsResponse
import com.devom.models.slots.RemoveAndUpdatePoojaItemRequest
import com.devom.models.slots.UpdateBookingStatusInput
import com.devom.models.slots.VerifyPoojaInput
import com.devom.utils.flow.apiFlow
import com.devom.utils.flow.cacheAwareFlow
import com.devom.utils.network.ResponseResult
import kotlinx.coroutines.flow.Flow

interface PanditSlotsRepository {
    suspend fun getAvailableSlots(
        panditId: String,
        cachePolicy: CachePolicy = CachePolicy.CacheAndNetwork,
    ): Flow<ResponseResult<List<GetAvailableSlotsResponse>>>

    suspend fun cancelBooking(input: CancelBookingInput): Flow<ResponseResult<String>>


    suspend fun createPanditSlot(createPanditSlotInput: CreatePanditSlotInput): Flow<ResponseResult<String>>
    suspend fun bookPanditSlot(bookPanditSlotRequest: BookPanditSlotInput): Flow<ResponseResult<BookPanditSlotResponse>>
    suspend fun getBookings(cachePolicy: CachePolicy = CachePolicy.CacheAndNetwork): Flow<ResponseResult<List<GetBookingsResponse>>>
    suspend fun getBookingById(bookingId: String): Flow<ResponseResult<GetBookingsResponse>>
    suspend fun getAllPanditByPoojaId(poojaId: Int): Flow<ResponseResult<List<GetAllPanditByPoojaIdResponse>>>
    suspend fun removePanditSlot(slotId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>>
    suspend fun verifyBooking(input : VerifyPoojaInput): Flow<ResponseResult<String>>

    suspend fun removeAndUpdateItemsInBooking(
        bookingId: String,
        input: RemoveAndUpdatePoojaItemRequest,
    ): Flow<ResponseResult<List<Int>>>

    suspend fun updateBookingStatus(input: UpdateBookingStatusInput): Flow<ResponseResult<String>>
}

class PanditSlotsRepositoryImpl : PanditSlotsRepository {
    private val panditSlotsRemoteDataSource: PanditSlotsRemoteDataSource =
        PanditSlotsRemoteDataSourceImpl()
    private val panditSlotsLocalDataSource: PanditSlotsLocalDataSource =
        PanditSlotsLocalDataSourceImpl()

    override suspend fun getAvailableSlots(
        panditId: String,
        cachePolicy: CachePolicy,
    ): Flow<ResponseResult<List<GetAvailableSlotsResponse>>> =
        cacheAwareFlow(cachePolicy = cachePolicy, fetchCache = {
            panditSlotsLocalDataSource.getAvailableSlots(panditId)
        }, saveCache = {
            panditSlotsLocalDataSource.saveAvailableSlots(panditId, it)
        }, fetchNetwork = {
            panditSlotsRemoteDataSource.getAvailableSlots(panditId)
        })

    override suspend fun cancelBooking(input: CancelBookingInput): Flow<ResponseResult<String>> = apiFlow {
        panditSlotsRemoteDataSource.cancelBooking(input)
    }


    override suspend fun getBookings(cachePolicy: CachePolicy): Flow<ResponseResult<List<GetBookingsResponse>>> =
        cacheAwareFlow(cachePolicy = cachePolicy, fetchCache = {
            panditSlotsLocalDataSource.getBookings()
        }, fetchNetwork = {
            panditSlotsRemoteDataSource.getBookings()
        }, saveCache = {
            panditSlotsLocalDataSource.saveBookings(it)
        })

    override suspend fun getBookingById(bookingId: String): Flow<ResponseResult<GetBookingsResponse>> =
        apiFlow {
            panditSlotsRemoteDataSource.getBookingById(bookingId)
        }

    override suspend fun getAllPanditByPoojaId(poojaId: Int): Flow<ResponseResult<List<GetAllPanditByPoojaIdResponse>>>  =apiFlow {
        panditSlotsRemoteDataSource.getAllPanditByPoojaId(poojaId)
    }

    override suspend fun removePanditSlot(slotId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>> =
        apiFlow {
            panditSlotsRemoteDataSource.removePanditSlot(slotId)
        }

    override suspend fun verifyBooking(input: VerifyPoojaInput): Flow<ResponseResult<String>> = apiFlow {
        panditSlotsRemoteDataSource.verifyBooking(input)
    }

    override suspend fun removeAndUpdateItemsInBooking(
        bookingId: String,
        input: RemoveAndUpdatePoojaItemRequest,
    ): Flow<ResponseResult<List<Int>>> = apiFlow {
        panditSlotsRemoteDataSource.removeAndUpdateItemsInBooking(bookingId, input)
    }

    override suspend fun updateBookingStatus(input: UpdateBookingStatusInput): Flow<ResponseResult<String>> =
        apiFlow {
            panditSlotsRemoteDataSource.updateBookingStatus(input)
        }

    override suspend fun createPanditSlot(createPanditSlotInput: CreatePanditSlotInput): Flow<ResponseResult<String>> =
        apiFlow {
            panditSlotsRemoteDataSource.createPanditSlot(createPanditSlotInput)
        }

    override suspend fun bookPanditSlot(bookPanditSlotRequest: BookPanditSlotInput): Flow<ResponseResult<BookPanditSlotResponse>> =
        apiFlow {
            panditSlotsRemoteDataSource.bookPanditSlot(bookPanditSlotRequest)
        }
}