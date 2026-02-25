package com.clipvault.android

import android.app.Application
import com.clipvault.android.di.androidModule
import com.clipvault.db.DatabaseDriverFactory
import com.clipvault.di.sharedModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class ClipVaultApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ClipVaultApp)
            modules(
                sharedModule,
                androidModule,
                module {
                    single { DatabaseDriverFactory(get()) }
                }
            )
        }
    }
}
