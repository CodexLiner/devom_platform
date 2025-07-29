package com.devom.domain.payment

import com.devom.data.repository.payment.PaymentRepository
import com.devom.data.repository.payment.PaymentRepositoryImpl

import com.devom.models.payment.WithdrawInput

class WithdrawMoneyUseCase {
    private val paymentRepository: PaymentRepository = PaymentRepositoryImpl()
    suspend operator fun invoke(request: WithdrawInput) = paymentRepository.withDrawMoney(request)
}