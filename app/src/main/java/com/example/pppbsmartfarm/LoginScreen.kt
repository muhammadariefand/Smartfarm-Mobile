package com.example.pppbsmartfarm

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val DarkBackground = Color(0xFF0E1F1C)
val NeonGreen = Color(0xFF4ADE80)
val TextWhite = Color(0xFFFFFFFF)
val TextGray = Color(0xFF889999)
val InputBorder = Color(0xFF2A4A45)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // === Judul ===
        Text(
            text = "Selamat Datang",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Spacer(modifier = Modifier.height(16.dp))

        // === Deskripsi ===
        Text(
            text = "Masukkan username dan password\nuntuk melanjutkan ke dashboard Anda",
            textAlign = TextAlign.Center,
            color = TextGray,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        // === Input Username ===
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            placeholder = { Text("Username", color = TextGray) },
            shape = RoundedCornerShape(50), // Membuat sudut melengkung penuh
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonGreen,
                unfocusedBorderColor = InputBorder,
                focusedContainerColor = DarkBackground,
                unfocusedContainerColor = DarkBackground,
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite,
                cursorColor = NeonGreen
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // === Input Password ===
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password", color = TextGray) },
            shape = RoundedCornerShape(50),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, contentDescription = "Toggle Password", tint = TextGray)
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonGreen,
                unfocusedBorderColor = InputBorder,
                focusedContainerColor = DarkBackground,
                unfocusedContainerColor = DarkBackground,
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite,
                cursorColor = NeonGreen
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // === Lupa Password ===
        Box(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Lupa Password",
                color = NeonGreen,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(top = 8.dp)
                    .clickable { /* Handle klik lupa password */ }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // === Tombol Login ===
        Button(
            onClick = { /* Handle Login */ },
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "Login", color = DarkBackground, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // === Tombol Kembali ===
        Button(
            onClick = { /* Handle Kembali */ },
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "Kembali ke Beranda", color = DarkBackground, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.weight(1f))

        // === Footer Links ===
        // Menggunakan AnnotatedString untuk teks berwarna beda dalam satu baris
        val footerText1 = buildAnnotatedString {
            append("Belum Punya Akun? ")
            withStyle(style = SpanStyle(color = NeonGreen, fontWeight = FontWeight.Bold)) {
                append("Hubungi Admin")
            }
        }
        Text(
            text = footerText1,
            color = TextGray,
            fontSize = 14.sp,
            modifier = Modifier.clickable { /* Handle Hubungi Admin */ }
        )

        Spacer(modifier = Modifier.height(8.dp))

        val footerText2 = buildAnnotatedString {
            append("Punya Masalah Akun? ")
            withStyle(style = SpanStyle(color = NeonGreen, fontWeight = FontWeight.Bold)) {
                append("Lapor di Sini")
            }
        }
        Text(
            text = footerText2,
            color = TextGray,
            fontSize = 14.sp,
            modifier = Modifier.clickable { /* Handle Lapor */ }
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
        LoginScreen()
}