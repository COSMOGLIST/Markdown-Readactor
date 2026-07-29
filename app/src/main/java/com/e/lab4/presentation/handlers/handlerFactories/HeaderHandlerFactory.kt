package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.HeaderHandler
import javax.inject.Inject

class HeaderHandlerFactory @Inject constructor(
    private val level: Int
) : HandlerFactory<HeaderHandler> {
    override fun create(nextHandler: Handler?): HeaderHandler {
        return HeaderHandler(level, nextHandler)
    }
}
