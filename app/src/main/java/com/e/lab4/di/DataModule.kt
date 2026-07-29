package com.e.lab4.di

import com.e.lab4.data.repositories.FileRepositoryImpl
import com.e.lab4.data.repositories.FileRepository
import dagger.Binds
import dagger.Module

@Module
abstract class DataModule {
    @Binds
    abstract fun bindFileRepository(impl: FileRepositoryImpl): FileRepository
}