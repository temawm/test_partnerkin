package com.partnerkin.test.feature_conference_detail.presentation.intent

sealed class ConferenceDetailScreenIntent {
    object LoadConferences : ConferenceDetailScreenIntent()
    data class Refresh(val page: Int = 1) : ConferenceDetailScreenIntent()
}