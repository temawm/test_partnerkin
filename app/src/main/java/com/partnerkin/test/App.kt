package com.partnerkin.test

import android.app.Application
import com.partnerkin.test.core.di.domainModule
import com.partnerkin.test.core.di.networkModule
import com.partnerkin.test.core.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@App)
            modules(
                listOf(
                    networkModule,
                    domainModule,
                    viewModelModule
                )

            )
        }
    }
}
