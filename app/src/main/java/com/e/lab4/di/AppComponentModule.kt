package com.e.lab4.di

import android.app.Application
import android.content.Context
import dagger.Binds
import dagger.Module

@Module
interface AppComponentModule {
    @Binds
    fun bindContext(application: Application): Context
}