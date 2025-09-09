package com.example.belajardb.ui.screen

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.belajardb.ui.screen.ui.theme.BelajarDbTheme
import com.example.belajardb.viewmodel.UsersVm
import com.example.belajardb.viewmodel.UsersVmFactory
import com.example.belajardb.R
class RegisterScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BelajarDbTheme {
                RegisterUi(
                    onRegisterSuccess = {
                        Toast.makeText(this, "Register berhasil!", Toast.LENGTH_SHORT).show()
                        finish() // balik ke login
                    },
                    onGoToLogin = {
                        Toast.makeText(this, "Balik ke Login", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterUi(
    modifier: Modifier = Modifier,
    onRegisterSuccess: () -> Unit = {},
    onGoToLogin: () -> Unit = {}
) {
    val context = LocalContext.current
    val usersVm: UsersVm = viewModel(factory = UsersVmFactory(context))

    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Observe hasil register
    val registerResult by usersVm.registerResult.observeAsState()

    LaunchedEffect(registerResult) {
        if (registerResult != null) {
            if (registerResult!! > 0) {
                Toast.makeText(context, "Akun berhasil dibuat", Toast.LENGTH_SHORT).show()
                onRegisterSuccess()
            } else {
                Toast.makeText(context, "Gagal daftar, coba lagi", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Register Akun") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0999E7),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = modifier.height(32.dp))
            Box(
                modifier = modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                Image(painterResource(R.drawable.regist), null, modifier = modifier.size(168.dp))
            }
            Text("Create Account", style = MaterialTheme.typography.titleLarge)
            Text(
                "Please fill the form to continue",
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(modifier = modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                modifier = modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = modifier.fillMaxWidth()
            )

            Spacer(modifier = modifier.height(32.dp))

            Button(
                onClick = {
                    if (email.isNotBlank() && username.isNotBlank() && password.isNotBlank()) {
                        usersVm.registerUser(email, username, password)
                    } else {
                        Toast.makeText(context, "Isi semua field dulu", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0999E7),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Register")
            }

            Spacer(modifier = modifier.height(8.dp))

            Row(
                modifier = modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Already have an account?", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = modifier.width(8.dp))
                Text(
                    "Login here!",
                    fontSize = 12.sp,
                    color = Color.Blue,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.clickable { onGoToLogin() }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Prev() {
    RegisterUi()
}
