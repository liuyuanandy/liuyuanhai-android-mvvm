package com.liuyuanhai.mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _user = MutableStateFlow<User?>(null)
    val user = _user.asStateFlow()

    fun loadUser() {
        viewModelScope.launch {
            _user.value = repository.fetchUser()
        }
    }
}
