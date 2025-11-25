package com.urlcrud.app.domain.model

/**
 * Domain model representing a URL item
 */
data class UrlItem(
    val id: Long = 0,
    val url: String,
    val imagePath: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
