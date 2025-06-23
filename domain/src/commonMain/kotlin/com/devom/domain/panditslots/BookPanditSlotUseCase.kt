package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.models.slots.BookPanditSlotInput

class BookPanditSlotUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend fun invoke(input : BookPanditSlotInput) = panditSlotsRemoteRepository.bookPanditSlot(input)
}