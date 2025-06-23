package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl

class GetBookingByIdUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend operator fun invoke(bookingId: String) = panditSlotsRemoteRepository.getBookingById(bookingId)
}