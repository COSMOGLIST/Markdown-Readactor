package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.NumericListHandler
import javax.inject.Inject

class NumericListHandlerFactory @Inject constructor() : HandlerFactory<NumericListHandler> {
    override fun create(nextHandler: Handler?): NumericListHandler {
        return NumericListHandler(nextHandler)
    }
}
