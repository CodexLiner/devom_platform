package com.devom.domain.auth

import com.devom.data.repository.user.UserRepository
import com.devom.data.repository.user.UserRepositoryImpl
import com.devom.models.auth.GoogleSignInRequest

class GoogleSignInUseCase {
    private val userRepository: UserRepository = UserRepositoryImpl()
    suspend operator fun invoke(input: GoogleSignInRequest) = userRepository.googleSignIn(input)
}