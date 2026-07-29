package com.e.lab4.presentation.handlers

import android.text.SpannableString

abstract class Handler(private val nextHandler: Handler?) {

    abstract fun handle(text: SpannableString) : SpannableString

    protected fun handleNext(text: SpannableString) : SpannableString {
        return nextHandler?.handle(text) ?: text
    }
}