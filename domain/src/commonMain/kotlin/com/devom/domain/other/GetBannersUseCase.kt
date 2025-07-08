package com.devom.domain.other

import com.devom.data.repository.other.OtherRepositoryImpl
import com.devom.utils.cachepolicy.CachePolicy

class GetBannersUseCase {
    private val repository = OtherRepositoryImpl()
    suspend operator fun invoke() = repository.getBanners()
}