package com.example.belajardb.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.belajardb.DatabaseHelper.DbHelper
import com.example.belajardb.Models.Users

class UsersVm(context: Context) : ViewModel() {

    private val db = DbHelper(context.applicationContext)

    // Status login
    private val _loginResult = MutableLiveData<Users?>()
    val loginResult: LiveData<Users?> get() = _loginResult

    private val _isLoginAttempted = MutableLiveData<Boolean>()
    val isLoginAttempted: LiveData<Boolean> get() = _isLoginAttempted

    // Status register
    private val _registerResult = MutableLiveData<Long>()
    val registerResult: LiveData<Long> get() = _registerResult

    fun registerUser(email: String, username: String, password: String) {
        val result = db.registUser(email, username, password)
        _registerResult.value = result
    }

    fun loginUser(username: String, password: String) {
        val user = db.loginUsers(username, password)
        _loginResult.value = user
        _isLoginAttempted.value = true
    }
}
