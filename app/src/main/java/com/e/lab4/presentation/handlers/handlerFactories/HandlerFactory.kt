package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.Handler

interface HandlerFactory<T : Handler> {
    fun create(nextHandler: Handler?): T
}