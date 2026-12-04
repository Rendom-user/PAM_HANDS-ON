package com.itera.pam.p8.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p8.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)
// `hasCameraPermission()` sudah diimplementasikan lewat expect/actual: cek
// ASLI di Android (ContextCompat.checkSelfPermission), stub `true` di
// iOS/Desktop karena model permission-nya berbeda dan di luar cakupan
// hands-on ini.
//
@Composable
fun Handson2Screen() {
    var hasPermission by remember { mutableStateOf(hasCameraPermission()) }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text(if (hasPermission) "Izin kamera: DIBERIKAN" else "Izin kamera: BELUM DIBERIKAN")
        Text(if (hasPermission) "Fitur yang memerlukan kamera dapat digunakan." else "Di Android, aktifkan izin kamera melalui Settings aplikasi untuk mengubah hasil pemeriksaan.")
        Button(onClick = { hasPermission = hasCameraPermission() }) {
            Text("Periksa Ulang Status")
        }
    }
}
