package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.ItalicsHandler
import javax.inject.Inject

class ItalicsHandlerFactory @Inject constructor() : HandlerFactory<ItalicsHandler> {
    override fun create(nextHandler: Handler?): ItalicsHandler {
        return ItalicsHandler(nextHandler)
    }
}
