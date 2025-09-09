package com.example.belajardb.ui.screen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.belajardb.ui.screen.ui.theme.BelajarDbTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.example.belajardb.Models.Biodata
import com.example.belajardb.viewmodel.BiodataVm
import com.example.belajardb.viewmodel.BiodataVmFactory

class HomeScreen : ComponentActivity() {
    private lateinit var viewModel: BiodataVm

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel = ViewModelProvider(this, BiodataVmFactory(this))[BiodataVm::class.java]

        setContent {
            BelajarDbTheme {
                HomeUI(
                    vm = viewModel,
                    onLogoutClick = {
                        val intent = Intent(this, LoginScreen::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()

                    }
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadBiodata()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeUI(modif: Modifier = Modifier, vm: BiodataVm? = null, onLogoutClick: () -> Unit = {}) {
    val biodataList by (vm?.biodataList?.collectAsState()
        ?: remember {
            mutableStateOf(
                listOf(
                    Biodata(1, "Farr", "11 PPLG", "2008-05-09", "Laki-laki", "Cirebon", "Ngoding", "Mie Ayam", 50, 170),
                    Biodata(2, "Shirley", "11 PPLG", "2007-12-01", "Perempuan", "Bandung", "Baca Buku", "Sushi", 45, 160)
                )
            )
        })
    var selectedBiodata by remember { mutableStateOf<Biodata?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var deleteDialog by remember { mutableStateOf(false)}
    var showDropdown by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row (modifier = modif.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
                        Text("Biodata DB")

                        Box{
                            IconButton(
                                onClick = {
                                    showDropdown = !showDropdown
                                }
                            ) {
                                Icon(Icons.Default.MoreVert, null, tint = Color.White)

                            }

                            DropdownMenu(
                                expanded = showDropdown,
                                onDismissRequest = {
                                    showDropdown = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = {
                                        Row (verticalAlignment = Alignment.CenterVertically){
                                            Icon(Icons.AutoMirrored.Filled.ExitToApp, null)
                                            Spacer(modif.width(12.dp))
                                            Text("Logout")
                                        }
                                    },
                                    onClick = {
                                        onLogoutClick()
                                    }
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0073FF),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                val intent = Intent(context, TambahDataScreen::class.java)
                context.startActivity(intent)
            },
                containerColor = Color.White
            ) {
                Text("+", fontSize = 24.sp)
            }
        },
        modifier = modif.fillMaxSize()
    ) { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(biodataList) { biodata ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 0.dp, vertical = 8.dp)
                        .clickable {
                            selectedBiodata = biodata
                            showDialog = true
                        },
                    elevation = CardDefaults.cardElevation(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(
                                    brush = Brush.linearGradient(
                                        colors = listOf(Color(0xFF5A90E0), Color(0xFF83CCFD))
                                    )
                                )
                                .padding(4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                biodata.nama.firstOrNull().toString(),
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // Biodata information
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = biodata.nama,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF333333),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Kelas: ${biodata.kelas}",
                                fontSize = 14.sp,
                                color = Color(0xFF666666)
                            )
                        }


                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "View details",
                                tint = Color(0xFF888888),
                                modifier = Modifier.size(20.dp)
                            )


                    }
                }
            }
        }
    }

    // 🔹 AlertDialog untuk opsi Lihat / Update / Delete
    if (showDialog && selectedBiodata != null) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Pilih Aksi") },
            text = { Text("Apa yang ingin dilakukan dengan data ini?") },
            confirmButton = {
                TextButton(onClick = {
                    val intent = Intent(context, LihatBiodataScreen::class.java).apply {
                        putExtra("id", selectedBiodata!!.id)
                        putExtra("nama", selectedBiodata!!.nama)
                        putExtra("kelas", selectedBiodata!!.kelas)
                        putExtra("tanggal_lahir", selectedBiodata!!.tanggal_lahir)
                        putExtra("gender", selectedBiodata!!.gender)
                        putExtra("alamat", selectedBiodata!!.alamat)
                        putExtra("hobi", selectedBiodata!!.hobi)
                        putExtra("makanan_favorit", selectedBiodata!!.makanan_favorit)
                        putExtra("bb", selectedBiodata!!.bb)
                        putExtra("tb", selectedBiodata!!.tb)
                    }
                    context.startActivity(intent)
                    showDialog = false
                }) {
                    Text("Lihat", color = Color.Black)
                }
            },
            containerColor = Color.White,
            textContentColor = Color.Black,
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        val intent = Intent(context, EditDataScreen::class.java).apply {
                            putExtra("id", selectedBiodata!!.id)
                            putExtra("nama", selectedBiodata!!.nama)
                            putExtra("kelas", selectedBiodata!!.kelas)
                            putExtra("tanggal_lahir", selectedBiodata!!.tanggal_lahir)
                            putExtra("gender", selectedBiodata!!.gender)
                            putExtra("alamat", selectedBiodata!!.alamat)
                            putExtra("hobi", selectedBiodata!!.hobi)
                            putExtra("makanan_favorit", selectedBiodata!!.makanan_favorit)
                            putExtra("bb", selectedBiodata!!.bb)
                            putExtra("tb", selectedBiodata!!.tb)
                        }
                        context.startActivity(intent)
                        showDialog = false
                    }) {
                        Text("Update", color = Color.Black)
                    }
                    TextButton(onClick = {
                        deleteDialog = true
                    }) {
                        Text("Delete", color = Color.Black)
                    }
                }
            }
        )
        if(deleteDialog){
            AlertDialog(
                onDismissRequest = {
                    deleteDialog = false
                },
                title = {
                    Text("Konfirmasi")
                },
                text = {
                    Text("Apakah ingin menghapus data ini?")
                },
                confirmButton = {
                    Button(
                        onClick = {
                            vm?.deleteBiodata(selectedBiodata!!.id)
                            deleteDialog = false
                            showDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        ),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text("Hapus")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            deleteDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Blue
                        ),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text("Batal")
                    }
                },
                containerColor = Color.White
            )
        }
    }
}


@Preview
@Composable
private fun prev() {
    HomeUI()
}