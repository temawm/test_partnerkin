package com.partnerkin.test.core.domain.repository

import com.partnerkin.test.core.domain.models.Conference
import com.partnerkin.test.core.domain.models.ConferenceDetail

interface IConferenceRepository {
    suspend fun getConferences(page: Int = 1, pageSize: Int = 5): Result<List<Conference>>
    suspend fun getConferenceDetail(): Result<ConferenceDetail>

}