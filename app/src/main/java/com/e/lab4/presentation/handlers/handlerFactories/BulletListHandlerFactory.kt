package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.Handler
import javax.inject.Inject

class BulletListHandlerFactory @Inject constructor() : HandlerFactory<BulletListHandler> {
    override fun create(nextHandler: Handler?): BulletListHandler {
        return BulletListHandler(nextHandler)
    }
}
