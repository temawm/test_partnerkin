package com.partnerkin.test.core.data.network

import com.partnerkin.test.core.data.dto.ConferenceDetailResponseDto
import com.partnerkin.test.core.data.dto.ConferenceListResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PartnerkinApi(
    private val client: HttpClient
) {
    companion object {
        private const val BASE_URL = "https://partnerkin.com/api_ios_test/"
        private const val API_KEY = "DMwdj29q@S29shslok2"
    }

    suspend fun getConferences(
        page: Int = 1,
        pageSize: Int = 5
    ): ConferenceListResponseDto {
        return client.get("${BASE_URL}list") {
            parameter("api_key", API_KEY)
            parameter("page", page)
            parameter("page_size", pageSize)
        }.body()
    }

    suspend fun getConferenceDetail(): ConferenceDetailResponseDto {
        return client.get("${BASE_URL}view") {
            parameter("api_key", API_KEY)
        }.body()
    }
}