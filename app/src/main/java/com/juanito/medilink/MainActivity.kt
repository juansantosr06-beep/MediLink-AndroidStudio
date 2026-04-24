package com.juanito.medilink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanito.medilink.ui.theme.MediLinkTheme

// DEFINICIÓN DE COLORES
val DarkBg = Color(0xFF0A0E14)
val CyanNeon = Color(0xFF00F2FE)
val GlassWhite = Color(0xFFFFFFFF).copy(alpha = 0.05f)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediLinkTheme {
                var currentScreen by remember { mutableStateOf("login") }
                var loggedUserName by remember { mutableStateOf("") }

                when (currentScreen) {
                    "login" -> {
                        LoginScreen(
                            onLoginSuccess = { emailIngresado ->
                                // Extraemos el nombre antes del @ para el saludo
                                loggedUserName = if (emailIngresado.contains("@")) {
                                    emailIngresado.substringBefore("@")
                                } else {
                                    emailIngresado
                                }
                                currentScreen = "dashboard"
                            },
                            onNavigateToRegister = { currentScreen = "register" }
                        )
                    }

                    "register" -> {
                        RegistroScreen(
                            onRegisterSuccess = {
                                currentScreen = "login" // O "dashboard" si quieres entrar directo
                            },
                            onBackToLogin = { currentScreen = "login" }
                        )
                    }

                    "dashboard" -> {
                        Scaffold(
                            containerColor = DarkBg,
                            floatingActionButton = {
                                FloatingActionButton(
                                    onClick = { /* Lógica de cámara próximamente */ },
                                    containerColor = CyanNeon,
                                    contentColor = Color.Black,
                                    shape = CircleShape
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AddAPhoto,
                                        contentDescription = "Escanear"
                                    )
                                }
                            }
                        ) { innerPadding ->
                            DashboardScreen(
                                userName = loggedUserName,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

// --- COMPOSABLES ---

@Composable
fun DashboardScreen(userName: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(text = "Hola de nuevo,", color = Color.Gray, fontSize = 16.sp)
        Text(
            text = userName,
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))
        StatusCard()
        Spacer(modifier = Modifier.height(16.dp))
        DoseCard()
    }
}

@Composable
fun StatusCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = GlassWhite,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(10.dp).background(Color.Green, CircleShape))
            Spacer(Modifier.width(8.dp))
            Text("SISTEMA ACTIVO", color = Color.White, fontSize = 12.sp)
        }
    }
}

@Composable
fun DoseCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White.copy(alpha = 0.1f),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("PRÓXIMA TOMA", color = CyanNeon, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text("Paracetamol", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("500mg • 1 tableta", color = Color.LightGray)

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { /* Acción */ },
                colors = ButtonDefaults.buttonColors(containerColor = CyanNeon),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("LISTO", color = Color.Black)
            }
        }
    }
}