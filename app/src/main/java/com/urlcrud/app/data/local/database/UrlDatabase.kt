package com.urlcrud.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.urlcrud.app.data.local.dao.UrlDao
import com.urlcrud.app.data.local.entity.UrlEntity

/**
 * Room database for URL storage
 */
@Database(
    entities = [UrlEntity::class],
    version = 1,
    exportSchema = false
)
abstract class UrlDatabase : RoomDatabase() {
    abstract fun urlDao(): UrlDao

    companion object {
        const val DATABASE_NAME = "url_database"
    }
}
