package com.devom.domain.other

import com.devom.data.repository.other.OtherRepositoryImpl

class ClearCacheUseCase {
    private val repository = OtherRepositoryImpl()
    operator fun invoke() = repository.clearCache()
}