package com.devom.data.server.panditslots

import com.devom.data.server.endpoints.PanditSlotsEndpoints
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
import com.devom.network.NetworkClient
import com.devom.network.utils.toResponseResult
import com.devom.utils.flow.runSafe
import com.devom.utils.network.ResponseResult
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow

interface PanditSlotsRemoteDataSource {

    suspend fun cancelBooking(cancelBookingInput: CancelBookingInput) : Flow<ResponseResult<String>>
    suspend fun getAvailableSlots(panditId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>>
    suspend fun createPanditSlot(createPanditSlotInput: CreatePanditSlotInput): Flow<ResponseResult<String>>
    suspend fun bookPanditSlot(bookPanditSlotRequest: BookPanditSlotInput): Flow<ResponseResult<BookPanditSlotResponse>>
    suspend fun getBookings(): Flow<ResponseResult<List<GetBookingsResponse>>>
    suspend fun getAllPanditByPoojaId(poojaId : Int) : Flow<ResponseResult<List<GetAllPanditByPoojaIdResponse>>>
    suspend fun removePanditSlot(slotId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>>
    suspend fun verifyBooking(input : VerifyPoojaInput): Flow<ResponseResult<String>>
    suspend fun removeAndUpdateItemsInBooking(
        bookingId: String,
        input: RemoveAndUpdatePoojaItemRequest,
    ): Flow<ResponseResult<List<Int>>>

    suspend fun getBookingById(bookingId: String): Flow<ResponseResult<GetBookingsResponse>>
    suspend fun updateBookingStatus(input: UpdateBookingStatusInput): Flow<ResponseResult<String>>
}

class PanditSlotsRemoteDataSourceImpl : PanditSlotsRemoteDataSource {
    private val ktorClient = NetworkClient.ktorClient
    override suspend fun cancelBooking(cancelBookingInput: CancelBookingInput): Flow<ResponseResult<String>> = runSafe {
        ktorClient.put(PanditSlotsEndpoints.CancelBooking.plus("/${cancelBookingInput.bookingId}")) {
            setBody(cancelBookingInput)
        }.toResponseResult()
    }

    override suspend fun getAvailableSlots(panditId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>> =
        runSafe {
            ktorClient.get(PanditSlotsEndpoints.GetAvailableSlots.plus("/$panditId"))
                .toResponseResult()
        }

    override suspend fun createPanditSlot(createPanditSlotInput: CreatePanditSlotInput): Flow<ResponseResult<String>> =
        runSafe {
            ktorClient.post(PanditSlotsEndpoints.CreatePanditSlot) {
                setBody(createPanditSlotInput)
            }.toResponseResult()
        }

    override suspend fun bookPanditSlot(bookPanditSlotRequest: BookPanditSlotInput): Flow<ResponseResult<BookPanditSlotResponse>> =
        runSafe {
            ktorClient.post(PanditSlotsEndpoints.BookPanditSlot) {
                setBody(bookPanditSlotRequest)
            }.toResponseResult()
        }

    override suspend fun getBookings(): Flow<ResponseResult<List<GetBookingsResponse>>> =
        runSafe {
            ktorClient.get(PanditSlotsEndpoints.GetBookings).toResponseResult()
        }

    override suspend fun getAllPanditByPoojaId(poojaId: Int): Flow<ResponseResult<List<GetAllPanditByPoojaIdResponse>>> =
        runSafe {
            ktorClient.get(PanditSlotsEndpoints.GetAllPanditByPoojaId.plus("/$poojaId/pandits"))
                .toResponseResult()
        }

    override suspend fun removePanditSlot(slotId: String): Flow<ResponseResult<List<GetAvailableSlotsResponse>>> =
        runSafe {
            ktorClient.delete(PanditSlotsEndpoints.RemovePanditSlot.plus("/$slotId"))
                .toResponseResult()
        }

    override suspend fun verifyBooking(input: VerifyPoojaInput): Flow<ResponseResult<String>> =
        runSafe {
            ktorClient.put(PanditSlotsEndpoints.VerifyBooking) {
                setBody(input)
            }.toResponseResult()
        }

    override suspend fun removeAndUpdateItemsInBooking(
        bookingId: String,
        input: RemoveAndUpdatePoojaItemRequest,
    ): Flow<ResponseResult<List<Int>>> =
        runSafe {
            ktorClient.post(
                PanditSlotsEndpoints.RemoveAndUpdateItemsInBooking.plus("/$bookingId/update-items")
            ) {
                setBody(input)
            }.toResponseResult()
        }

    override suspend fun getBookingById(bookingId: String): Flow<ResponseResult<GetBookingsResponse>> =
        runSafe {
            ktorClient.get(PanditSlotsEndpoints.GetBookingById.plus("/$bookingId"))
                .toResponseResult()
        }

    override suspend fun updateBookingStatus(input: UpdateBookingStatusInput): Flow<ResponseResult<String>> =
        runSafe {
            ktorClient.put(PanditSlotsEndpoints.UpdateBookingStatus) {
                setBody(input)
            }.toResponseResult()
        }
}
