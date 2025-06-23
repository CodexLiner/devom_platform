package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.utils.cachepolicy.CachePolicy

class GetAvailableSlotsUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend fun invoke(panditId : String , cachePolicy: CachePolicy = CachePolicy.CacheAndNetwork) = panditSlotsRemoteRepository.getAvailableSlots(panditId , cachePolicy)
}