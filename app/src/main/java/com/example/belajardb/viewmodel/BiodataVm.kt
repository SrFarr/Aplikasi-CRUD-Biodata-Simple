package com.example.belajardb.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.belajardb.DatabaseHelper.DbHelper
import com.example.belajardb.Models.Biodata
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BiodataVm(context: Context) : ViewModel() {
    private val db = DbHelper(context.applicationContext)

    private val _biodataList = MutableStateFlow<List<Biodata>>(emptyList())
    val biodataList: StateFlow<List<Biodata>> = _biodataList

    fun loadBiodata() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                db.GetBiodata()
            }
            _biodataList.value = data
        }
    }

    fun insertBiodata(
        nama: String,
        kelas: String,
        tanggal_lahir: String,
        gender: String,
        alamat: String,
        hobi: String,
        makanan_favorit: String,
        bb: String,
        tb: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            db.InsertBiodata(
                nama,
                kelas,
                tanggal_lahir,
                gender,
                alamat,
                hobi,
                makanan_favorit,
                bb.toInt(),
                tb.toInt()
            )
            loadBiodata() // refresh list
        }
    }

    fun updateBiodata(
        id: Int,
        nama: String,
        kelas: String,
        tanggal_lahir: String,
        gender: String,
        alamat: String,
        hobi: String,
        makanan_favorit: String,
        bb: Int,
        tb: Int
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            db.updateBiodata(
                id,
                nama,
                kelas,
                tanggal_lahir,
                gender,
                alamat,
                hobi,
                makanan_favorit,
                bb,
                tb
            )
            loadBiodata()
        }
    }

    fun deleteBiodata(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            db.deleteBiodata(id)
            loadBiodata()
        }
    }
}
