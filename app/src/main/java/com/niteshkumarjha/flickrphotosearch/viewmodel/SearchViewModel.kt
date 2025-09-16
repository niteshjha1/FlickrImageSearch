package com.niteshkumarjha.flickrphotosearch.viewmodel

import com.niteshkumarjha.flickrphotosearch.data.model.PhotoModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.niteshkumarjha.flickrphotosearch.data.api.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val _photos = MutableStateFlow<List<PhotoModel>>(emptyList())
    val photos: StateFlow<List<PhotoModel>> = _photos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun searchPhotos(query: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitInstance.api.searchPhotos(text = query)
                _photos.value = response.photos.photo
            } catch (e: Exception) {
                e.printStackTrace()
                _photos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
