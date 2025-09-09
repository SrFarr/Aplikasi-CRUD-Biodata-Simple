package com.example.belajardb.ui.screen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.belajardb.R
import com.example.belajardb.ui.theme.BelajarDbTheme
import com.example.belajardb.viewmodel.BiodataVm
import com.example.belajardb.viewmodel.BiodataVmFactory

class EditDataScreen : ComponentActivity() {
    private lateinit var viewModel: BiodataVm

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel = ViewModelProvider(this, BiodataVmFactory(this))[BiodataVm::class.java]

        val id = intent.getIntExtra("id", -1)
        val nama = intent.getStringExtra("nama") ?: ""
        val kelas = intent.getStringExtra("kelas") ?: ""
        val tanggal = intent.getStringExtra("tanggal_lahir") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val alamat = intent.getStringExtra("alamat") ?: ""
        val hobi = intent.getStringExtra("hobi") ?: ""
        val makananFav = intent.getStringExtra("makanan_favorit") ?: ""
        val bb = intent.getIntExtra("bb", 0)
        val tb = intent.getIntExtra("tb", 0)

        setContent {
            BelajarDbTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    EditDataUI(
                        vm = viewModel,
                        id = id,
                        defaultNama = nama,
                        defaultKelas = kelas,
                        defaultTanggal = tanggal,
                        defaultGender = gender,
                        defaultAlamat = alamat,
                        defaultHobi = hobi,
                        defaultMakanan = makananFav,
                        defaultBb = bb,
                        defaultTb = tb
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditDataUI(
    vm: BiodataVm,
    id: Int,
    defaultNama: String,
    defaultKelas: String,
    defaultTanggal: String,
    defaultGender: String,
    defaultAlamat: String,
    defaultHobi: String,
    defaultMakanan: String,
    defaultBb: Int,
    defaultTb: Int
) {
    var nama by remember { mutableStateOf(defaultNama) }
    var kelas by remember { mutableStateOf(defaultKelas) }
    var tanggalLahir by remember { mutableStateOf(defaultTanggal) }
    var gender by remember { mutableStateOf(defaultGender) }
    var alamat by remember { mutableStateOf(defaultAlamat) }
    var hobi by remember { mutableStateOf(defaultHobi) }
    var makananFav by remember { mutableStateOf(defaultMakanan) }
    var bb by remember { mutableStateOf(defaultBb.toString()) }
    var tb by remember { mutableStateOf(defaultTb.toString()) }

    val kelasList = listOf("11 PPLG", "11 AKL")
    val hobiList = listOf("Ngoding", "Olahraga", "Makan")
    val makananFavList = listOf("Nasi Goreng", "Mie Ayam", "Bakso")

    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        IconButton(onClick = { (context as? ComponentActivity)?.finish() }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                        Text("Edit Data Screen")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1900FF),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.dbimg),
                        contentDescription = "Db Image"
                    )
                }
            }

            // Nama
            item {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Kelas dropdown
            item {
                DropdownFieldEdit(
                    label = "Kelas",
                    options = kelasList,
                    selectedOption = kelas,
                    onOptionSelected = { kelas = it }
                )
            }

            // Gender radio
            item {
                Text("Gender")
                Row {
                    listOf("Laki-laki", "Perempuan").forEach { option ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(end = 16.dp)
                        ) {
                            RadioButton(
                                selected = gender == option,
                                onClick = { gender = option }
                            )
                            Text(option)
                        }
                    }
                }
            }

            // Hobi dropdown
            item {
                DropdownFieldEdit(
                    label = "Hobi",
                    options = hobiList,
                    selectedOption = hobi,
                    onOptionSelected = { hobi = it }
                )
            }

            // Tanggal lahir
            item {
                OutlinedTextField(
                    value = tanggalLahir,
                    onValueChange = { tanggalLahir = it },
                    label = { Text("Tanggal Lahir") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Makanan favorit dropdown
            item {
                DropdownFieldEdit(
                    label = "Makanan Favorit",
                    options = makananFavList,
                    selectedOption = makananFav,
                    onOptionSelected = { makananFav = it }
                )
            }

            // BB & TB
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = bb,
                        onValueChange = { bb = it },
                        label = { Text("BB (kg)") },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = tb,
                        onValueChange = { tb = it },
                        label = { Text("TB (cm)") },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Alamat
            item {
                OutlinedTextField(
                    value = alamat,
                    onValueChange = { alamat = it },
                    label = { Text("Alamat") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Update button
            item {
                Button(
                    onClick = {
                        if (id != -1) {
                            vm.updateBiodata(
                                id,
                                nama,
                                kelas,
                                tanggalLahir,
                                gender,
                                alamat,
                                hobi,
                                makananFav,
                                bb.toIntOrNull() ?: 0,
                                bb.toIntOrNull() ?: 0
                            )
                            showDialog = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0073FF),
                        contentColor = Color.White
                    )
                ) {
                    Text("Update Data")
                }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Success") },
                text = { Text("Data berhasil diupdate") },
                confirmButton = {
                    TextButton(onClick = {
                        showDialog = false
                        (context as? ComponentActivity)?.finish()
                    }) {
                        Text("OK")
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownFieldEdit(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onOptionSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}
