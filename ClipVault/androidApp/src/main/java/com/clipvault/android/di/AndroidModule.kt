package com.clipvault.android.di

import com.clipvault.android.ui.capture.CaptureViewModel
import com.clipvault.android.ui.gallery.GalleryViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val androidModule = module {
    viewModel { CaptureViewModel(get()) }
    viewModel { GalleryViewModel(get()) }
}
