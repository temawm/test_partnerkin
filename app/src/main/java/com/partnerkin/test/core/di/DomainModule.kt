package com.partnerkin.test.core.di

import com.partnerkin.test.core.domain.usecase.GetConferenceDetailUseCase
import com.partnerkin.test.core.domain.usecase.GetConferencesUseCase
import org.koin.dsl.module

val domainModule = module {
    single { GetConferencesUseCase(get())}
    single { GetConferenceDetailUseCase(get())}
}