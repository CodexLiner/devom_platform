package com.devom.domain.helpandsupport

import com.devom.data.repository.helpandsupport.HelpAndSupportRepositoryImpl
import com.devom.network.getUser
import com.devom.utils.cachepolicy.CachePolicy

class GetAllTicketsUseCase {
    val helpAndSupportRepository = HelpAndSupportRepositoryImpl()
    suspend operator fun invoke(cachePolicy: CachePolicy = CachePolicy.CacheAndNetwork , userId : String? = getUser().userId.toString()) = helpAndSupportRepository.getAllTickets(cachePolicy , userId)
}