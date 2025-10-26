package com.partnerkin.test.core.di

import com.partnerkin.test.feature_calendar.presentation.viewmodel.ConferenceListViewModel
import com.partnerkin.test.feature_conference_detail.presentation.viewmodel.ConferenceDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { ConferenceListViewModel(get()) }
    viewModel { ConferenceDetailViewModel(get()) }
}