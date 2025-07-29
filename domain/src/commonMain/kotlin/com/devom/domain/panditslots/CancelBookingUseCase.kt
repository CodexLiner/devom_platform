package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.models.slots.CancelBookingInput

class CancelBookingUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend fun invoke(input : CancelBookingInput) = panditSlotsRemoteRepository.cancelBooking(input)
}