package com.partnerkin.test.feature_calendar.presentation.state

import com.partnerkin.test.core.domain.models.Conference

data class ConferenceListScreenState(
    val conferences: List<Conference> = emptyList(),
    val error: String? = null
)
