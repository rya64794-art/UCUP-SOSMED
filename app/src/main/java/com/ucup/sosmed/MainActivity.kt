
package com.ucup.sosmed

import android.os.Bundle
import android.graphics.BitmapFactory
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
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
    var service by remember { mutableStateOf("Desain konten") }
    var details by remember { mutableStateOf("") }
    var showPayment by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val qrBitmap = remember {
        runCatching {
            context.assets.open("qris_ucup_store.jpg").use {
                BitmapFactory.decodeStream(it)
            }
        }.getOrNull()
    }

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
            Text("SOCIAL MEDIA CREATIVE SERVICE", color = Color.LightGray)

            Spacer(Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                )
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("DASHBOARD", color = Gold)
                    Text(
                        "Layanan kreatif dan konsultasi media sosial",
                        color = Color.White
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
            Text("PILIH LAYANAN", color = Gold)

            Spacer(Modifier.height(10.dp))

            listOf(
                "Desain konten",
                "Editing video",
                "Konsultasi akun"
            ).forEach {
                Row {
                    RadioButton(
                        selected = service == it,
                        onClick = { service = it },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Gold
                        )
                    )
                    Text(
                        it,
                        color = Color.White,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            Text("Detail pesanan", color = Color.White)

            OutlinedTextField(
                value = details,
                onValueChange = { details = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Jelaskan kebutuhan kamu")
                }
            )

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = { showPayment = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold
                )
            ) {
                Text(
                    "LANJUT KE PEMBAYARAN",
                    color = Black,
                    fontWeight = FontWeight.Bold
                )
            }

            if (showPayment) {
                Spacer(Modifier.height(24.dp))

                Text(
                    "PEMBAYARAN QRIS",
                    color = Gold,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                if (qrBitmap != null) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Image(
                            bitmap = qrBitmap.asImageBitmap(),
                            contentDescription = "QRIS UCUP STORE",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                } else {
                    Text(
                        "Gambar QRIS belum ditemukan.",
                        color = Color.Red
                    )
                }

                Spacer(Modifier.height(12.dp))
                Text(
                    "Layanan: $service",
                    color = Color.White
                )
                Text(
                    "Verifikasi pembayaran dilakukan manual.",
                    color = Gold
                )
            }

            Spacer(Modifier.height(30.dp))
            Text(
                "UCUP SOSMED • VERSION 1.0",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}
