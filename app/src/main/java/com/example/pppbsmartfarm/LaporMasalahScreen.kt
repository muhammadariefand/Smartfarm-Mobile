package com.example.pppbsmartfarm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pppbsmartfarm.ui.theme.DarkBackground
import com.example.pppbsmartfarm.ui.theme.InputBorder
import com.example.pppbsmartfarm.ui.theme.NeonGreen
import com.example.pppbsmartfarm.ui.theme.TextGray
import com.example.pppbsmartfarm.ui.theme.TextWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaporMasalahScreen() {
    var namaLengkap by remember { mutableStateOf("") }
    var nomorWhatsApp by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // === Judul ===
        Text(
            text = "Jangan Khawatir",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Spacer(modifier = Modifier.height(16.dp))

        // === Deskripsi ===
        Text(
            text = "Silahkan masukkan Nama Lengkap dan\nNomor WhatsApp Anda",
            textAlign = TextAlign.Center,
            color = TextGray,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        // === Input Nama Lengkap ===
        OutlinedTextField(
            value = namaLengkap,
            onValueChange = { namaLengkap = it },
            placeholder = { Text("Nama Lengkap", color = TextGray) },
            shape = RoundedCornerShape(50), // Sudut melengkung penuh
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

        // === Input Nomor WhatsApp ===
        OutlinedTextField(
            value = nomorWhatsApp,
            onValueChange = { nomorWhatsApp = it },
            placeholder = { Text("Nomor WhatsApp", color = TextGray) },
            shape = RoundedCornerShape(50),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), // Set keyboard ke tipe Telepon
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

        Spacer(modifier = Modifier.height(32.dp))

        // === Tombol Kirim ===
        Button(
            onClick = { /* Handle Kirim Laporan */ },
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "Kirim", color = DarkBackground, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // === Tombol Kembali ke Login ===
        Button(
            onClick = { /* Handle Kembali ke Login */ },
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "Kembali ke Login", color = DarkBackground, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LaporMasalahScreenPreview() {
    LaporMasalahScreen()
}