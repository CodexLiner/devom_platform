package com.devom.payment

class Payment {
    val getWalletBalanceUseCase by lazy { com.devom.domain.payment.GetWalletBalanceUseCase() }
    val getWalletTransactionsUseCase by lazy { com.devom.domain.payment.GetWalletTransactionsUseCase() }
    val getBankDetailsUseCase by lazy { com.devom.domain.payment.GetBankDetailsUseCase() }
    val addBankDetailsUseCase by lazy { com.devom.domain.payment.AddBankDetailsUseCase() }
    val addWalletBalanceUseCase by lazy { com.devom.domain.payment.AddWalletBalanceUseCase() }
    val createOrderUseCase by lazy { com.devom.domain.payment.CreateOrderUseCase() }
    val verifyTransactionUseCase by lazy { com.devom.domain.payment.VerifyTransactionUseCase() }
    val withdrawMoneyUseCase by lazy { com.devom.domain.payment.WithdrawMoneyUseCase() }
}