package com.urlcrud.app.domain.repository

import com.urlcrud.app.domain.model.UrlItem
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for URL operations
 */
interface UrlRepository {
    fun getAllUrls(): Flow<List<UrlItem>>
    suspend fun getUrlById(id: Long): UrlItem?
    suspend fun insertUrl(urlItem: UrlItem): Long
    suspend fun updateUrl(urlItem: UrlItem)
    suspend fun deleteUrl(urlItem: UrlItem)
    suspend fun deleteUrlById(id: Long)
    fun getUrlCount(): Flow<Int>
}
