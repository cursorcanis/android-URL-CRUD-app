package com.urlcrud.app.di

import android.content.Context
import androidx.room.Room
import com.urlcrud.app.data.local.dao.UrlDao
import com.urlcrud.app.data.local.database.UrlDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for database dependencies
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideUrlDatabase(@ApplicationContext context: Context): UrlDatabase {
        return Room.databaseBuilder(
            context,
            UrlDatabase::class.java,
            UrlDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideUrlDao(database: UrlDatabase): UrlDao {
        return database.urlDao()
    }
}
