package com.example.belajardb.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class UsersVmFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UsersVm::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UsersVm(context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
