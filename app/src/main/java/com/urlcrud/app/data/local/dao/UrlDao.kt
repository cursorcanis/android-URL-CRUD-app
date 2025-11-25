package com.urlcrud.app.data.local.dao

import androidx.room.*
import com.urlcrud.app.data.local.entity.UrlEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for URL CRUD operations
 */
@Dao
interface UrlDao {

    @Query("SELECT * FROM urls ORDER BY createdAt DESC")
    fun getAllUrls(): Flow<List<UrlEntity>>

    @Query("SELECT * FROM urls WHERE id = :id")
    suspend fun getUrlById(id: Long): UrlEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUrl(url: UrlEntity): Long

    @Update
    suspend fun updateUrl(url: UrlEntity)

    @Delete
    suspend fun deleteUrl(url: UrlEntity)

    @Query("DELETE FROM urls WHERE id = :id")
    suspend fun deleteUrlById(id: Long)

    @Query("SELECT COUNT(*) FROM urls")
    fun getUrlCount(): Flow<Int>
}
