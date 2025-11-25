package com.urlcrud.app.presentation.url_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.urlcrud.app.domain.model.UrlItem
import com.urlcrud.app.domain.repository.UrlRepository
import com.urlcrud.app.util.ImageHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for URL list screen
 */
@HiltViewModel
class UrlListViewModel @Inject constructor(
    private val repository: UrlRepository
) : ViewModel() {

    // State for URL to delete
    private val _urlToDelete = MutableStateFlow<UrlItem?>(null)
    val urlToDelete: StateFlow<UrlItem?> = _urlToDelete.asStateFlow()

    // Combine URLs and count for UI state
    val uiState: StateFlow<UrlListUiState> = combine(
        repository.getAllUrls(),
        repository.getUrlCount()
    ) { urls, count ->
        UrlListUiState(
            urls = urls,
            totalCount = count
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UrlListUiState()
    )

    fun showDeleteDialog(urlItem: UrlItem) {
        _urlToDelete.value = urlItem
    }

    fun dismissDeleteDialog() {
        _urlToDelete.value = null
    }

    fun deleteUrl(urlItem: UrlItem) {
        viewModelScope.launch {
            // Delete associated image if exists
            urlItem.imagePath?.let { ImageHelper.deleteImage(it) }
            // Delete from database
            repository.deleteUrl(urlItem)
            // Dismiss dialog
            dismissDeleteDialog()
        }
    }
}

/**
 * UI state for URL list screen
 */
data class UrlListUiState(
    val urls: List<UrlItem> = emptyList(),
    val totalCount: Int = 0
)
