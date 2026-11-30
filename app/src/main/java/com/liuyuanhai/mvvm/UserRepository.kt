package com.liuyuanhai.mvvm

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class UserRepository {
    suspend fun fetchUser(): User = withContext(Dispatchers.IO) {
        delay(5_000)
        User(userName = "张三")
    }
}
