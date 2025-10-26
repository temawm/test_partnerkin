package com.partnerkin.test.core.domain.usecase

import com.partnerkin.test.core.data.repository.ConferenceRepository
import com.partnerkin.test.core.domain.models.Conference

class GetConferencesUseCase(
    private val repository: ConferenceRepository
) {
    suspend operator fun invoke(page: Int = 1, pageSize: Int = 5): Result<List<Conference>> {
        return repository.getConferences(page, pageSize)
    }
}