package com.e.lab4.di

import com.e.lab4.presentation.handlers.BulletListHandler
import com.e.lab4.presentation.handlers.CrossedHandler
import com.e.lab4.presentation.handlers.Handler
import com.e.lab4.presentation.handlers.HeaderHandler
import com.e.lab4.presentation.handlers.ImageHandler
import com.e.lab4.presentation.handlers.ItalicsHandler
import com.e.lab4.presentation.handlers.NumericListHandler
import com.e.lab4.presentation.handlers.TableHandler
import com.e.lab4.presentation.handlers.ThickHandler
import com.e.lab4.presentation.handlers.handlerFactories.BulletListHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.CrossedHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.HandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.HeaderHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.ImageHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.ItalicsHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.NumericListHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.TableHandlerFactory
import com.e.lab4.presentation.handlers.handlerFactories.ThickHandlerFactory
import dagger.Module
import dagger.Provides
import javax.inject.Named

@Module
object HandlerModule {

    @Provides
    @Named("header1")
    fun provideHeaderHandlerFactory1(): HandlerFactory<HeaderHandler> =
        HeaderHandlerFactory(1)

    @Provides
    @Named("header2")
    fun provideHeaderHandlerFactory2(): HandlerFactory<HeaderHandler> =
        HeaderHandlerFactory(2)

    @Provides
    @Named("header3")
    fun provideHeaderHandlerFactory3(): HandlerFactory<HeaderHandler> =
        HeaderHandlerFactory(3)

    @Provides fun provideBulletListFactory(): HandlerFactory<BulletListHandler> = BulletListHandlerFactory()
    @Provides fun provideNumericListFactory(): HandlerFactory<NumericListHandler> = NumericListHandlerFactory()
    @Provides fun provideTableFactory(): HandlerFactory<TableHandler> = TableHandlerFactory()
    @Provides fun provideImageFactory(): HandlerFactory<ImageHandler> = ImageHandlerFactory()
    @Provides fun provideThickFactory(): HandlerFactory<ThickHandler> = ThickHandlerFactory()
    @Provides fun provideItalicsFactory(): HandlerFactory<ItalicsHandler> = ItalicsHandlerFactory()
    @Provides fun provideCrossedFactory(): HandlerFactory<CrossedHandler> = CrossedHandlerFactory()

    @Provides
    fun provideHandlerChain(
        @Named("header1") header1: HandlerFactory<HeaderHandler>,
        @Named("header2") header2: HandlerFactory<HeaderHandler>,
        @Named("header3") header3: HandlerFactory<HeaderHandler>,
        bullet: HandlerFactory<BulletListHandler>,
        numeric: HandlerFactory<NumericListHandler>,
        table: HandlerFactory<TableHandler>,
        image: HandlerFactory<ImageHandler>,
        thick: HandlerFactory<ThickHandler>,
        italics: HandlerFactory<ItalicsHandler>,
        crossed: HandlerFactory<CrossedHandler>
    ): Handler {
        var chain: Handler? = null

        chain = image.create(chain)
        chain = table.create(chain)
        chain = numeric.create(chain)
        chain = bullet.create(chain)
        chain = header3.create(chain)
        chain = header2.create(chain)
        chain = header1.create(chain)
        chain = crossed.create(chain)
        chain = italics.create(chain)
        chain = thick.create(chain)

        return chain
    }
}

