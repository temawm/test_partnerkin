package com.partnerkin.test.core.domain.usecase

import com.partnerkin.test.core.data.repository.ConferenceRepository
import com.partnerkin.test.core.domain.models.ConferenceDetail

class GetConferenceDetailUseCase(
    private val repository: ConferenceRepository
) {
    suspend operator fun invoke(): Result<ConferenceDetail> {
        return repository.getConferenceDetail()
    }
}