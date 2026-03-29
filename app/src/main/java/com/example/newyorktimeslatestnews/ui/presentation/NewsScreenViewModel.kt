package com.example.newyorktimeslatestnews.ui.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newyorktimeslatestnews.data.NYTNewsServiceImpl
import com.example.newyorktimeslatestnews.data.Resource
import com.example.newyorktimeslatestnews.data.entity.NewsResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class NewsScreenViewModel @Inject constructor(
    private val repository: NYTNewsServiceImpl
) : ViewModel() {

    private val _newsState = MutableStateFlow<Resource<NewsResponse>>(Resource.Loading())
    val newsState: StateFlow<Resource<NewsResponse>> = _newsState.asStateFlow()

    init {
        getTopNews()
    }

    fun getTopNews() {
        viewModelScope.launch {
            _newsState.value = Resource.Loading()
            _newsState.value = repository.getNYTTopNews()
        }
    }
}