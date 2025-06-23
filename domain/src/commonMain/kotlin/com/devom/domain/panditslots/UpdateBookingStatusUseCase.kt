package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.models.slots.UpdateBookingStatusInput

class UpdateBookingStatusUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend operator fun invoke(input: UpdateBookingStatusInput) = panditSlotsRemoteRepository.updateBookingStatus(input)
}