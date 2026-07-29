package com.e.lab4.presentation.handlers.handlerFactories

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.ImageHandler
import javax.inject.Inject

class ImageHandlerFactory @Inject constructor() : HandlerFactory<ImageHandler> {
    override fun create(nextHandler: Handler?): ImageHandler {
        return ImageHandler(nextHandler)
    }
}
