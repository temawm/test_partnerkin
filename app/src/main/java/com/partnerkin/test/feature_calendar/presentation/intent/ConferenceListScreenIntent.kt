package com.partnerkin.test.feature_calendar.presentation.intent

sealed class ConferenceListScreenIntent {
    object LoadConferences : ConferenceListScreenIntent()
    data class Refresh(val page: Int = 1) : ConferenceListScreenIntent()
}
