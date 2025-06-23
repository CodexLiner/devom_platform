package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.models.slots.RemoveAndUpdatePoojaItemRequest

class RemoveAndAddPoojaItemUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository =
        PanditSlotsRepositoryImpl()

    suspend operator fun invoke(
        bookingId: String,
        input: RemoveAndUpdatePoojaItemRequest,

        ) = panditSlotsRemoteRepository.removeAndUpdateItemsInBooking(bookingId, input)
}