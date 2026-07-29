package com.e.lab4.di

import dagger.android.AndroidInjector
import dagger.android.DaggerApplication

class MarkdownRedactorApplication : DaggerApplication() {
    override fun applicationInjector(): AndroidInjector<out DaggerApplication> {
        return DaggerAppComponent.factory().create(this)
    }
}