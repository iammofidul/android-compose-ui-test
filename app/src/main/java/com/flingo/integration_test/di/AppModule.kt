package com.flingo.integration_test.di

import com.flingo.integration_test.data.repository.AuthRepository
import com.flingo.integration_test.data.repository.VideoRepository
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import com.flingo.integration_test.presentation.viewmodel.LoginViewModel
import com.flingo.integration_test.presentation.viewmodel.HomeViewModel

val appModule = module {
    // Repositories
    single<AuthRepository> { AuthRepository() }
    single<VideoRepository> { VideoRepository() }
    
    // ViewModels
    viewModel { LoginViewModel(get()) }
    viewModel { HomeViewModel(get()) }
}

