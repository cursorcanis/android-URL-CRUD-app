package com.urlcrud.app.di

import com.urlcrud.app.data.repository.UrlRepositoryImpl
import com.urlcrud.app.domain.repository.UrlRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for repository bindings
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUrlRepository(
        urlRepositoryImpl: UrlRepositoryImpl
    ): UrlRepository
}
