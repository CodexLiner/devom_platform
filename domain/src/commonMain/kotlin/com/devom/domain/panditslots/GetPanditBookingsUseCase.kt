package com.devom.domain.panditslots


import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.utils.cachepolicy.CachePolicy

class GetPanditBookingsUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend operator fun invoke(cachePolicy: CachePolicy = CachePolicy.CacheAndNetwork) = panditSlotsRemoteRepository.getBookings(cachePolicy)
}