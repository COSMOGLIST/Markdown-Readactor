package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.NumericListHandler
import com.e.lab4.presentation.handlers.ThickHandler
import javax.inject.Inject

class ThickHandlerFactory @Inject constructor() : HandlerFactory<ThickHandler> {
    override fun create(nextHandler: Handler?): ThickHandler {
        return ThickHandler(nextHandler)
    }
}
