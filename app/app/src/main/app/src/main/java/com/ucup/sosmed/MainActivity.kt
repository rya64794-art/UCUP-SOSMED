package com.ucup.sosmed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF101010)
private val Gold = Color(0xFFFFC83D)
private val Panel = Color(0xFF202020)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UcupApp() }
    }
}

@Composable
fun UcupApp() {
    var platform by remember { mutableStateOf("Instagram") }
    var username by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("Followers") }
    var amount by remember { mutableStateOf("100") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Black)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                "UCUP SOSMED",
                color = Gold,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black
            )
            Text("SOCIAL MEDIA SERVICE", color = Color.LightGray)

            Spacer(Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("DASHBOARD", color = Gold, fontWeight = FontWeight.Bold)
                    Text(
                        "Kelola pesanan layanan media sosial",
                        color = Color.White
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("Status: Siap digunakan", color = Color.Green)
                }
            }

            Spacer(Modifier.height(24.dp))
            Text("BUAT PESANAN", color = Gold, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(10.dp))
            Text("Platform", color = Color.White)
            ChoiceField(
                value = platform,
                options = listOf("Instagram", "TikTok", "YouTube", "Facebook", "Telegram", "WhatsApp"),
                onChange = { platform = it }
            )

            Spacer(Modifier.height(12.dp))
            Text("Jenis layanan", color = Color.White)
            ChoiceField(
                value = service,
                options = listOf("Followers", "Likes", "Views", "Komentar"),
                onChange = { service = it }
            )

            Spacer(Modifier.height(12.dp))
            Text("Username atau tautan akun", color = Color.White)
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Masukkan username atau tautan") },
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))
            Text("Jumlah pesanan", color = Color.White)
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(20.dp))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Gold)
            ) {
                Text("LANJUTKAN", color = Black, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(20.dp))
            Text(
                "UCUP SOSMED • Versi 1.0",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun ChoiceField(
    value: String,
    options: List<String>,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(value, color = Gold)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
