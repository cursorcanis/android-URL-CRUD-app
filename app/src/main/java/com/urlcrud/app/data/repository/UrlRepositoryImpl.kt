package com.urlcrud.app.data.repository

import com.urlcrud.app.data.local.dao.UrlDao
import com.urlcrud.app.data.local.entity.UrlEntity
import com.urlcrud.app.domain.model.UrlItem
import com.urlcrud.app.domain.repository.UrlRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of UrlRepository
 * Handles data mapping between entity and domain models
 */
class UrlRepositoryImpl @Inject constructor(
    private val urlDao: UrlDao
) : UrlRepository {

    override fun getAllUrls(): Flow<List<UrlItem>> {
        return urlDao.getAllUrls().map { entities ->
            entities.map { it.toUrlItem() }
        }
    }

    override suspend fun getUrlById(id: Long): UrlItem? {
        return urlDao.getUrlById(id)?.toUrlItem()
    }

    override suspend fun insertUrl(urlItem: UrlItem): Long {
        return urlDao.insertUrl(urlItem.toEntity())
    }

    override suspend fun updateUrl(urlItem: UrlItem) {
        urlDao.updateUrl(urlItem.toEntity())
    }

    override suspend fun deleteUrl(urlItem: UrlItem) {
        urlDao.deleteUrl(urlItem.toEntity())
    }

    override suspend fun deleteUrlById(id: Long) {
        urlDao.deleteUrlById(id)
    }

    override fun getUrlCount(): Flow<Int> {
        return urlDao.getUrlCount()
    }

    // Mapping functions
    private fun UrlEntity.toUrlItem() = UrlItem(
        id = id,
        url = url,
        imagePath = imagePath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun UrlItem.toEntity() = UrlEntity(
        id = id,
        url = url,
        imagePath = imagePath,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
