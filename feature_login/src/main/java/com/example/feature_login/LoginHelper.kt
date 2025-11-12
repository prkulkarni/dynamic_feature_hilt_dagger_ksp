package com.example.feature_login

import com.example.myapp.UserRepository

class LoginHelper(private val repo: UserRepository) {
    fun login(name: String) = repo.loginUser(name)
}
