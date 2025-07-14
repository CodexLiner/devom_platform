package com.devom.domain.panditslots

import com.devom.data.repository.panditslots.PanditSlotsRepository
import com.devom.data.repository.panditslots.PanditSlotsRepositoryImpl
import com.devom.models.slots.VerifyPoojaInput

class VerifyPoojaUseCase {
    private val panditSlotsRemoteRepository: PanditSlotsRepository = PanditSlotsRepositoryImpl()

    suspend operator fun invoke(input: VerifyPoojaInput) =
        panditSlotsRemoteRepository.verifyBooking(input)

}