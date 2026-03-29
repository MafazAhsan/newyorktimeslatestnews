package com.example.newyorktimeslatestnews.di

import com.example.newyorktimeslatestnews.data.INYTNewsService
import com.example.newyorktimeslatestnews.data.NYTNewsServiceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class NewsModule {

    //Remote
    @Singleton
    @Binds
    abstract fun provideNewsService(
        moviesServiceImpl: NYTNewsServiceImpl
    ): INYTNewsService

}