package com.e.lab4.di

import android.app.Application
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjectionModule
import dagger.android.AndroidInjector
import javax.inject.Singleton

@Singleton
@Component(modules = [
    AndroidInjectionModule::class,
    ViewModelModule::class,
    ActivityModule::class,
    DataModule::class,
    AppModule::class,
    HandlerModule::class,
])
interface AppComponent : AndroidInjector<MarkdownRedactorApplication> {
    @Component.Factory
    interface Factory {
        fun create(@BindsInstance application: Application): AppComponent
    }
}