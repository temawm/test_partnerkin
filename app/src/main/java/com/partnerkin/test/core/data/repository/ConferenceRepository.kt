package com.partnerkin.test.core.data.repository

import com.partnerkin.test.core.data.mappers.toDomain
import com.partnerkin.test.core.data.network.PartnerkinApi
import com.partnerkin.test.core.domain.models.Conference
import com.partnerkin.test.core.domain.models.ConferenceDetail
import com.partnerkin.test.core.domain.repository.IConferenceRepository
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class ConferenceRepository(
    private val api: PartnerkinApi
): IConferenceRepository {

    override suspend fun getConferences(
        page: Int,
        pageSize: Int
    ): Result<List<Conference>> {
        return try {
            val responseDto = api.getConferences(page, pageSize)

            val conferences = responseDto.data.result
                .map { it.conference.toDomain() }

            Result.success(conferences)

        } catch (e: IOException) {
            Result.failure(Exception("Сетевая ошибка: ${e.message}", e))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(Exception("Ошибка при получении конференций: ${e.message}", e))
        }
    }

    override suspend fun getConferenceDetail(): Result<ConferenceDetail> {
        return try {
            val responseDto = api.getConferenceDetail()

            if (responseDto.error != null) {
                return Result.failure(Exception(responseDto.error))
            }

            val conferenceDetail = responseDto.data.toDomain()
            Result.success(conferenceDetail)

        } catch (e: IOException) {
            Result.failure(Exception("Сетевая ошибка: ${e.message}", e))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(Exception("Ошибка при получении деталей конференции: ${e.message}", e))
        }
    }
}