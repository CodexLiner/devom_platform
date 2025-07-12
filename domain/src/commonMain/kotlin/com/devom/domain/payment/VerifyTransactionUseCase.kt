package com.devom.domain.payment

import com.devom.data.repository.payment.PaymentRepository
import com.devom.data.repository.payment.PaymentRepositoryImpl
import com.devom.models.payment.VerifyTransactionRequest
import com.devom.models.pooja.CreatePoojaInput

class VerifyTransactionUseCase {
    private val paymentRepository: PaymentRepository = PaymentRepositoryImpl()
    suspend fun invoke(input: VerifyTransactionRequest) = paymentRepository.verifyTransaction(input)
}