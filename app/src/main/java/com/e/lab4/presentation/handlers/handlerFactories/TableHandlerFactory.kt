package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.TableHandler
import javax.inject.Inject

class TableHandlerFactory @Inject constructor() : HandlerFactory<TableHandler> {
    override fun create(nextHandler: Handler?): TableHandler {
        return TableHandler(nextHandler)
    }
}
