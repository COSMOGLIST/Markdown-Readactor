package com.e.lab4.di

import android.app.Application
import com.e.lab4.data.repositories.FileRepository
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.viewModel.MainViewModel
import com.e.lab4.presentation.viewModel.MainViewModelFactory
import dagger.Module
import dagger.Provides

@Module
class ViewModelModule {

    @Provides
    fun provideMainViewModel(
        application: Application,
        repository: FileRepository,
        handlerChain: Handler,
    ) = MainViewModel(application, repository, handlerChain)

    @Provides
    fun provideMainViewModelFactory(viewModel: MainViewModel) = MainViewModelFactory(viewModel)
}