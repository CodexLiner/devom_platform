package com.devom.domain.payment

import com.devom.data.repository.payment.PaymentRepository
import com.devom.data.repository.payment.PaymentRepositoryImpl
import com.devom.models.payment.AddWalletBalanceRequest

class AddWalletBalanceUseCase {
    private val paymentRepository: PaymentRepository = PaymentRepositoryImpl()
    suspend operator fun invoke(request: AddWalletBalanceRequest) = paymentRepository.addWalletBalance(request)
}