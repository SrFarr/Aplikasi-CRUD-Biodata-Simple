package com.example.belajardb.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.belajardb.R
import com.example.belajardb.ui.screen.ui.theme.BelajarDbTheme

class LihatBiodataScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val nama = intent.getStringExtra("nama") ?: ""
        val kelas = intent.getStringExtra("kelas") ?: ""
        val tanggal = intent.getStringExtra("tanggal_lahir") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val alamat = intent.getStringExtra("alamat") ?: ""
        val hobi = intent.getStringExtra("hobi") ?: ""
        val makanan = intent.getStringExtra("makanan_favorit") ?: ""
        val bb = intent.getIntExtra("bb", 0)
        val tb = intent.getIntExtra("tb", 0)

        setContent {
            BelajarDbTheme {
                BiodataApp(nama, kelas, tanggal, gender, alamat, hobi, makanan, bb, tb)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BiodataApp(
    nama: String,
    kelas: String,
    tanggal: String,
    gender: String,
    alamat: String,
    hobi: String,
    makanan: String,
    bb: Int,
    tb: Int
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Biodata $nama",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? ComponentActivity)?.finish()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF0063CC),
                    titleContentColor = Color.White,
                )
            )
        },
        content = { innerPadding ->
            BiodataDetailUi(
                nama = nama,
                kelas = kelas,
                tanggal = tanggal,
                gender = gender,
                alamat = alamat,
                hobi = hobi,
                makanan = makanan,
                bb = bb,
                tb = tb,
                modifier = Modifier.padding(innerPadding)
            )
        }
    )
}

@Composable
fun BiodataDetailUi(
    nama: String,
    kelas: String,
    tanggal: String,
    gender: String,
    alamat: String,
    hobi: String,
    makanan: String,
    bb: Int,
    tb: Int,
    modifier: Modifier = Modifier
) {
    // Calculate BMI
    val bmi = if (tb > 0) bb.toDouble() / ((tb.toDouble() / 100) * (tb.toDouble() / 100)) else 0.0

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
    ) {
        // Profile Header - Fixed height
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF0063CC), Color(0xFF2196F3))
                    )
                )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                // Profile Image with initial
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = nama.firstOrNull()?.toString() ?: "U",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0063CC)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = nama,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                Text(
                    text = kelas,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.9f),
                    maxLines = 1
                )
            }
        }

        // Content - Fixed height with no scrolling
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Compact Personal Information Card
            CompactInfoCard(
                title = "Informasi Pribadi",
                iconRes = R.drawable.person
            ) {
                CompactBiodataItem(label = "Tanggal Lahir", value = tanggal)
                CompactBiodataItem(label = "Jenis Kelamin", value = gender)
                CompactBiodataItem(label = "Alamat", value = alamat, maxLines = 2)
            }

            // Compact Additional Information Card
            CompactInfoCard(
                title = "Informasi Tambahan",
                iconRes = R.drawable.ic_info
            ) {
                CompactBiodataItem(label = "Hobi", value = hobi, maxLines = 1)
                CompactBiodataItem(label = "Makanan Favorit", value = makanan, maxLines = 1)
            }

            // Compact Stats Card
            CompactInfoCard(
                title = "Statistik Fisik",
                iconRes = R.drawable.ic_stats
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CompactStatItem(value = "$bb kg", label = "Berat")
                    CompactStatItem(value = "$tb cm", label = "Tinggi")
                    CompactStatItem(value = "%.1f".format(bmi), label = "BMI")
                }
            }
        }
    }
}

@Composable
fun CompactInfoCard(
    title: String,
    iconRes: Int,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = title,
                    modifier = Modifier.size(20.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0063CC)
                )
            }

            content()
        }
    }
}

@Composable
fun CompactBiodataItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    maxLines: Int = 1
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 2.dp),
            maxLines = maxLines
        )
        if (maxLines == 1) {
            Divider(
                modifier = Modifier.padding(vertical = 6.dp),
                thickness = 0.5.dp,
                color = Color.LightGray.copy(alpha = 0.3f)
            )
        }
    }
}

@Composable
fun CompactStatItem(value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0063CC)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun Prev() {
    BelajarDbTheme {
        BiodataApp(
            nama = "Farrel Ahmad",
            kelas = "10 PPLG 1",
            tanggal = "15 April 2008",
            gender = "Laki-laki",
            alamat = "Bandung, Jawa Barat",
            hobi = "Coding, Gaming",
            makanan = "Bakso, Mie Ayam",
            bb = 70,
            tb = 190
        )
    }
}