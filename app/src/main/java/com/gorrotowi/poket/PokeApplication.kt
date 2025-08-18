package com.gorrotowi.poket

import android.app.Application
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class PokeApplication : Application(), SingletonImageLoader.Factory {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PokeApplication)
            modules()
        }
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader {
        return imageCacheLoader(context)
    }
}