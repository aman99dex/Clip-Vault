package com.clipvault.di

import com.clipvault.db.ClipVaultDatabase
import com.clipvault.db.DatabaseDriverFactory
import com.clipvault.repository.VideoRepository
import com.clipvault.repository.VideoRepositoryImpl
import org.koin.dsl.module

val sharedModule = module {
    single {
        val driver = get<DatabaseDriverFactory>().createDriver()
        ClipVaultDatabase(driver)
    }
    single<VideoRepository> { VideoRepositoryImpl(get()) }
}
