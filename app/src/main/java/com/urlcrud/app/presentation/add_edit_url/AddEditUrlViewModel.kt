package com.urlcrud.app.presentation.add_edit_url

import android.content.Context
import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.urlcrud.app.domain.model.UrlItem
import com.urlcrud.app.domain.repository.UrlRepository
import com.urlcrud.app.util.ImageHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Add/Edit URL screen
 */
@HiltViewModel
class AddEditUrlViewModel @Inject constructor(
    private val repository: UrlRepository,
    @ApplicationContext private val context: Context,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val urlId: Long? = savedStateHandle.get<Long>("urlId")

    private val _uiState = MutableStateFlow(AddEditUrlUiState())
    val uiState: StateFlow<AddEditUrlUiState> = _uiState.asStateFlow()

    init {
        // Load URL if editing
        urlId?.let { id ->
            viewModelScope.launch {
                repository.getUrlById(id)?.let { urlItem ->
                    _uiState.update {
                        it.copy(
                            url = urlItem.url,
                            imagePath = urlItem.imagePath,
                            isEditMode = true
                        )
                    }
                }
            }
        }
    }

    fun onUrlChange(url: String) {
        _uiState.update { it.copy(url = url, urlError = null) }
    }

    fun onImageSelected(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val imagePath = ImageHelper.saveImageFromUri(context, uri)

            _uiState.update {
                it.copy(
                    imagePath = imagePath,
                    isLoading = false
                )
            }
        }
    }

    fun onRemoveImage() {
        _uiState.value.imagePath?.let { ImageHelper.deleteImage(it) }
        _uiState.update { it.copy(imagePath = null) }
    }

    fun saveUrl(onSuccess: () -> Unit) {
        val currentState = _uiState.value

        // Validate URL
        if (currentState.url.isBlank()) {
            _uiState.update { it.copy(urlError = "URL cannot be empty") }
            return
        }

        if (!isValidUrl(currentState.url)) {
            _uiState.update { it.copy(urlError = "Please enter a valid URL") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                if (currentState.isEditMode && urlId != null) {
                    // Update existing URL
                    repository.updateUrl(
                        UrlItem(
                            id = urlId,
                            url = currentState.url,
                            imagePath = currentState.imagePath,
                            updatedAt = System.currentTimeMillis()
                        )
                    )
                } else {
                    // Insert new URL
                    repository.insertUrl(
                        UrlItem(
                            url = currentState.url,
                            imagePath = currentState.imagePath
                        )
                    )
                }

                onSuccess()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        urlError = "Failed to save URL: ${e.message}"
                    )
                }
            }
        }
    }

    private fun isValidUrl(url: String): Boolean {
        return try {
            val urlPattern = Regex(
                "^(https?://)?(www\\.)?[-a-zA-Z0-9@:%._+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b([-a-zA-Z0-9()@:%_+.~#?&/=]*)$"
            )
            urlPattern.matches(url)
        } catch (e: Exception) {
            false
        }
    }
}

/**
 * UI state for Add/Edit URL screen
 */
data class AddEditUrlUiState(
    val url: String = "",
    val imagePath: String? = null,
    val urlError: String? = null,
    val isLoading: Boolean = false,
    val isEditMode: Boolean = false
)
