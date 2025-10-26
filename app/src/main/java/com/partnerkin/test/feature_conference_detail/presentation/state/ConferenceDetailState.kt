package com.partnerkin.test.feature_conference_detail.presentation.state

import com.partnerkin.test.core.domain.models.ConferenceDetail

data class ConferenceDetailState(
    val conference: ConferenceDetail? = null,
    val error: String? = null,
)