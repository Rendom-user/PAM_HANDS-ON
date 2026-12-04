package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// Hands-on 3: Offline-First — Tampilkan & Hapus Catatan
// Gunakan CatatanRepository dari Handson2Repository.kt (yang sudah kamu
// lengkapi) untuk menampilkan daftar catatan dalam LazyColumn, form untuk
// menambah catatan baru, dan tombol hapus per item.
//
@Composable
fun Handson3Screen(database: AppDatabase) {
    val repository = remember(database) { CatatanRepository(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Hands-on 3: Catatan Offline")
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul catatan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi catatan") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            enabled = judul.isNotBlank() && isi.isNotBlank(),
            onClick = {
                val judulBaru = judul.trim()
                val isiBaru = isi.trim()
                scope.launch(Dispatchers.Default) {
                    repository.tambah(judulBaru, isiBaru)
                }
                judul = ""
                isi = ""
            }
        ) { Text("Tambah Catatan") }

        if (catatanList.isEmpty()) {
            Text("Belum ada catatan. Catatan disimpan di perangkat dan bisa dibuka tanpa internet.")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(catatanList, key = { it.id }) { catatan ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                            Text(catatan.judul)
                            Text(catatan.isi)
                        }
                        Button(onClick = {
                            scope.launch(Dispatchers.Default) { repository.hapus(catatan.id) }
                        }) { Text("Hapus") }
                    }
                }
            }
        }
    }
}
