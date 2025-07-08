package com.devom.domain.auth

import com.devom.data.repository.user.UserRepository
import com.devom.data.repository.user.UserRepositoryImpl
import com.devom.models.auth.SaveUserDeviceTokenRequest
import io.ktor.utils.io.core.Input

class SaveDeviceTokenUseCase {
    private val userRepository: UserRepository = UserRepositoryImpl()
    suspend operator fun invoke(input: SaveUserDeviceTokenRequest) =
        userRepository.saveDevice(input)
}