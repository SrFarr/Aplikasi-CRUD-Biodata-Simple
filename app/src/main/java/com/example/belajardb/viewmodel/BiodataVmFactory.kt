package com.example.belajardb.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class BiodataVmFactory(private val context: Context): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(BiodataVm::class.java)){
            @Suppress("UNCHECKED_CAST")
            return BiodataVm(context) as T
        }
        throw IllegalArgumentException("Unknown Vm")
    }
}