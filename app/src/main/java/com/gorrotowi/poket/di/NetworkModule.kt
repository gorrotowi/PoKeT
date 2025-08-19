package com.gorrotowi.poket.di

import com.gorrotowi.poket.BuildConfig
import com.gorrotowi.poket.data.datasource.network.pokemondetail.PokemonDetailService
import com.gorrotowi.poket.data.datasource.network.pokemonlist.PokeListService
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

val networkModule = module {
    single { provideHttpClient(get()) }
    single { provideMoshi() }
    single { provideConverterFactory() }
    single { provideNetworkClient(get(), get()) }
    single { providePokeListService(get()) }
    single { providePokemonDetailService(get()) }
    single { provideOkhttpLoggingInterceptor() }
}

fun provideHttpClient(interceptor: HttpLoggingInterceptor): OkHttpClient {
    return OkHttpClient
        .Builder()
        .addInterceptor(interceptor)
        .build()
}

fun provideOkhttpLoggingInterceptor(): HttpLoggingInterceptor {
    return HttpLoggingInterceptor().apply {
        level =
            if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
    }
}

fun provideMoshi(): Moshi {
    return Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
}

fun provideConverterFactory(): MoshiConverterFactory {
    return MoshiConverterFactory.create(provideMoshi())
}

fun provideNetworkClient(
    okHttpClient: OkHttpClient,
    moshiConverterFactory: MoshiConverterFactory,
): Retrofit {
    return Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .client(okHttpClient)
        .addConverterFactory(moshiConverterFactory)
        .build()
}

fun providePokeListService(retrofit: Retrofit): PokeListService {
    return retrofit.create(PokeListService::class.java)
}

fun providePokemonDetailService(retrofit: Retrofit): PokemonDetailService {
    return retrofit.create(PokemonDetailService::class.java)
}
