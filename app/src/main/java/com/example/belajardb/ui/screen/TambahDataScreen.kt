package com.example.belajardb.ui.screen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.belajardb.ui.theme.BelajarDbTheme
import com.example.belajardb.viewmodel.BiodataVm
import com.example.belajardb.R
import com.example.belajardb.viewmodel.BiodataVmFactory

class TambahDataScreen : ComponentActivity() {
    private lateinit var viewModel: BiodataVm

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel = ViewModelProvider(this, BiodataVmFactory(this))[BiodataVm::class.java]

        setContent {
            BelajarDbTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TambahDataUI(vm = viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahDataUI(
    modif: Modifier = Modifier,
    vm: BiodataVm? = null, // Ubah menjadi nullable untuk preview
    onSaveSuccess: () -> Unit = {} // Tambahkan callback untuk preview
) {
    var nama by remember { mutableStateOf("") }
    var kelas by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var hobi by remember { mutableStateOf("") }
    var makananFav by remember { mutableStateOf("") }
    var bb by remember { mutableStateOf("") }
    var tb by remember { mutableStateOf("") }

    val kelasList = listOf("10 PPLG 1", "10 PPLG 2", "11 PPLG 1", "11 PPLG 2", "11 AKL")
    val hobiList = listOf("Ngoding", "Olahraga", "Makan", "Membaca", "Menulis", "Musik", "Game")
    val makananFavList = listOf("Nasi Goreng", "Mie Ayam", "Bakso", "Sate", "Gado-gado", "Rendang")
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tambah Data Siswa",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (vm != null) {
                                // Untuk penggunaan normal
                                val intent = Intent(context, HomeScreen::class.java)
                                context.startActivity(intent)
                            } else {
                                // Untuk preview, panggil callback
                                onSaveSuccess()
                            }
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0063CC),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modif
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .background(Color(0xFFF5F7FA)),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = modif.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.dbimg),
                        contentDescription = "Database Image",
                        modifier = Modifier.size(120.dp)
                    )
                }
                Text(
                    text = "Form Biodata Siswa",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0063CC),
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Personal Information Section
            item {
                Text(
                    text = "Informasi Pribadi",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0063CC),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            item {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Lengkap") },
                    modifier = modif.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF0063CC),
                        unfocusedBorderColor = Color.Gray
                    )
                )
            }

            // Dropdown kelas
            item {
                DropdownField(
                    label = "Kelas",
                    options = kelasList,
                    selectedOption = kelas,
                    onOptionSelected = { kelas = it }
                )
            }

            // Gender radio button
            item {
                Column {
                    Text(
                        text = "Jenis Kelamin",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        listOf("Laki-laki", "Perempuan").forEach { option ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .selectable(
                                        selected = gender == option,
                                        onClick = { gender = option }
                                    )
                                    .padding(8.dp)
                            ) {
                                RadioButton(
                                    selected = gender == option,
                                    onClick = { gender = option },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = Color(0xFF0063CC)
                                    )
                                )
                                Text(
                                    option,
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = tanggalLahir,
                    onValueChange = { tanggalLahir = it },
                    label = { Text("Tanggal Lahir (YYYY-MM-DD)") },
                    modifier = modif.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF0063CC),
                        unfocusedBorderColor = Color.Gray
                    )
                )
            }

            item {
                OutlinedTextField(
                    value = alamat,
                    onValueChange = { alamat = it },
                    label = { Text("Alamat") },
                    modifier = modif.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF0063CC),
                        unfocusedBorderColor = Color.Gray
                    ),
                    maxLines = 3
                )
            }

            // Additional Information Section
            item {
                Text(
                    text = "Informasi Tambahan",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0063CC),
                    modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
                )
            }

            // Dropdown hobi
            item {
                DropdownField(
                    label = "Hobi",
                    options = hobiList,
                    selectedOption = hobi,
                    onOptionSelected = { hobi = it }
                )
            }

            item {
                DropdownField(
                    label = "Makanan Favorit",
                    options = makananFavList,
                    selectedOption = makananFav,
                    onOptionSelected = { makananFav = it }
                )
            }

            // Row untuk BB & TB
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = bb,
                        onValueChange = {
                            if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                                bb = it
                            }
                        },
                        label = { Text("Berat Badan (kg)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF0063CC),
                            unfocusedBorderColor = Color.Gray
                        )
                    )
                    OutlinedTextField(
                        value = tb,
                        onValueChange = {
                            if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                                tb = it
                            }
                        },
                        label = { Text("Tinggi Badan (cm)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF0063CC),
                            unfocusedBorderColor = Color.Gray
                        )
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (validateForm(nama, kelas, gender, tanggalLahir, alamat, hobi, makananFav, bb, tb)) {
                            // Untuk penggunaan normal dengan ViewModel
                            vm?.insertBiodata(
                                nama,
                                kelas,
                                tanggalLahir,
                                gender,
                                alamat,
                                hobi,
                                makananFav,
                                bb,
                                tb
                            )
                            // Untuk preview tanpa ViewModel
                            showDialog = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0063CC),
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 8.dp
                    )
                ) {
                    Text(
                        text = "Simpan Data",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = {
                    showDialog = false
                },
                title = {
                    Text("Data Berhasil Disimpan")
                },
                text = {
                    if (vm != null) {
                        Text("Data biodata telah berhasil disimpan ke database.")
                    } else {
                        Text("Preview: Data akan disimpan ke database.")
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showDialog = false
                            if (vm != null) {
                                (context as? ComponentActivity)?.finish()
                            } else {
                                // Untuk preview, panggil callback
                                onSaveSuccess()
                            }
                        },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = Color(0xFF0063CC)
                        )
                    ) {
                        Text("OK")
                    }
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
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
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF0063CC),
                unfocusedBorderColor = Color.Gray
            )
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { selectionOption ->
                DropdownMenuItem(
                    text = { Text(selectionOption) },
                    onClick = {
                        onOptionSelected(selectionOption)
                        expanded = false
                    }
                )
            }
        }
    }
}

private fun validateForm(
    nama: String,
    kelas: String,
    gender: String,
    tanggalLahir: String,
    alamat: String,
    hobi: String,
    makananFav: String,
    bb: String,
    tb: String
): Boolean {
    // Add your validation logic here
    return nama.isNotBlank() && kelas.isNotBlank() && gender.isNotBlank() &&
            tanggalLahir.isNotBlank() && alamat.isNotBlank()
}

// Preview function untuk TambahDataUI
@Preview(showBackground = true)
@Composable
fun TambahDataUIPreview() {
    BelajarDbTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            TambahDataUI(
                vm = null, // Gunakan null untuk preview
                onSaveSuccess = {
                    // Callback untuk preview ketika simpan berhasil
                    println("Preview: Data berhasil disimpan")
                }
            )
        }
    }
}

// Preview function untuk DropdownField
@Preview(showBackground = true)
@Composable
fun DropdownFieldPreview() {
    BelajarDbTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            var selected by remember { mutableStateOf("") }
            DropdownField(
                label = "Kelas",
                options = listOf("10 PPLG 1", "10 PPLG 2", "11 PPLG 1", "11 PPLG 2", "11 AKL"),
                selectedOption = selected,
                onOptionSelected = { selected = it }
            )
        }
    }
}