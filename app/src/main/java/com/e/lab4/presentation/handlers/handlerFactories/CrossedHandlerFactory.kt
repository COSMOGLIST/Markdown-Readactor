package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.CrossedHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.NumericListHandler
import com.e.lab4.presentation.handlers.ThickHandler
import javax.inject.Inject

class CrossedHandlerFactory @Inject constructor() : HandlerFactory<CrossedHandler> {
    override fun create(nextHandler: Handler?): CrossedHandler {
        return CrossedHandler(nextHandler)
    }
}
