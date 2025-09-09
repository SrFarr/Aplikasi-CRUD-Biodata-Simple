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
import com.example.belajardb.R
import com.example.belajardb.ui.screen.ui.theme.BelajarDbTheme
import com.example.belajardb.viewmodel.UsersVm
import com.example.belajardb.viewmodel.UsersVmFactory

class LoginScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BelajarDbTheme {
                LoginUi(
                    onLoginClick = {
                        // TODO: navigate ke HomeActivity
                        Toast.makeText(this, "Login Success!", Toast.LENGTH_SHORT).show()
                    },
                    onGoToRegist = {
                        // TODO: navigate ke RegisterScreen
                        Toast.makeText(this, "Go to Register", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginUi(
    modif: Modifier = Modifier,
    onLoginClick: () -> Unit = {},
    onGoToRegist: () -> Unit = {}
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    // ViewModel
    val usersVm: UsersVm = viewModel(factory = UsersVmFactory(context))

    val loginResult by usersVm.loginResult.observeAsState()
    val isLoginAttempted by usersVm.isLoginAttempted.observeAsState(false)

    // Handle login result
    LaunchedEffect(loginResult, isLoginAttempted) {
        if (isLoginAttempted) {
            if (loginResult != null) {
                Toast.makeText(context, "Welcome ${loginResult!!.username}", Toast.LENGTH_SHORT).show()
                onLoginClick()
            } else {
                Toast.makeText(context, "Username atau password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Biodata App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0999E7),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modif
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = modif.height(64.dp))

            Box(
                modifier = modif.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(painterResource(R.drawable.auth), null)
            }

            Text("Login", style = MaterialTheme.typography.titleLarge)
            Text(
                "Please login using your username and password to continue",
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(modifier = modif.height(12.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                modifier = modif.fillMaxWidth()
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = modif.fillMaxWidth()
            )

            Spacer(modifier = modif.height(32.dp))
            Button(
                onClick = {
                    if (username.isNotBlank() && password.isNotBlank()) {
                        usersVm.loginUser(username, password)
                    } else {
                        Toast.makeText(context, "Isi username & password dulu", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = modif.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0999E7),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Login")
            }

            Spacer(modifier = modif.height(8.dp))
            Row(
                modifier = modif.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Don't have an account?", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = modif.width(8.dp))
                Text(
                    "Sign Up Now!",
                    fontSize = 12.sp,
                    color = Color.Blue,
                    fontWeight = FontWeight.Bold,
                    modifier = modif.clickable { onGoToRegist() }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginUiPreview() {
    BelajarDbTheme {
        LoginUi(
            onLoginClick = {},
            onGoToRegist = {}
        )
    }
}

