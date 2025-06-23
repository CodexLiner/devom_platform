package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl

class GetAllPanditByPoojaId {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()
    suspend fun invoke(poojaId: Int) = panditSlotsRemoteRepository.getAllPanditByPoojaId(poojaId)
}