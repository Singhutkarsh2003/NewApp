package com.example.newsapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    private val repository: NewsRepository
) : ViewModel() {

    private val _newsState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val newsState: StateFlow<NewsUiState> = _newsState

    init {
        getNews()
    }

    fun getNews() {
        viewModelScope.launch {
            _newsState.value = NewsUiState.Loading

            try {
                val response = repository.getTopHeadlines()

                if (response.isSuccessful) {
                    val articles = response.body()?.articles ?: emptyList()
                    _newsState.value = NewsUiState.Success(articles)
                } else {
                    _newsState.value =
                        NewsUiState.Error("Error: ${response.message()}")
                }

            } catch (e: Exception) {
                _newsState.value =
                    NewsUiState.Error(e.localizedMessage ?: "Something went wrong")
            }
        }
    }

    fun refreshNews() {
        getNews()
    }
}