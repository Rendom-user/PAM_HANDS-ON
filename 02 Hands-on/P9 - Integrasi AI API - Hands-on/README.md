# Hands-on Pertemuan 9 — Integrasi AI API

Proyek KMP + Compose Multiplatform untuk mengintegrasikan Gemini API melalui Ktor, menyusun prompt dengan instruksi sistem, dan membuat UI chat sederhana. Paket aplikasi sudah disesuaikan ke `com.itera.pam.p9`.

## Latihan

1. **Panggil Gemini API** — `RealAiRepository` mengirim request JSON melalui Ktor, mengambil teks respons, dan mengembalikan error yang dapat ditampilkan UI. API key dikirim melalui header `x-goog-api-key`.
2. **Prompt engineering** — `buildPrompt()` menyisipkan instruksi berbahasa Indonesia sebelum pertanyaan pengguna. Jawaban latihan memakai repository simulasi agar bisa dicoba tanpa API key.
3. **Chat AI** — daftar pesan, input, status loading, dan balasan mock yang muncul setelah jeda. Tidak perlu API key.

## Menjalankan di Android

Buka folder ini di Android Studio, tunggu Gradle sync, pilih konfigurasi `composeApp` dan emulator Android, lalu tekan Run. Build dan pemasangan APK berhasil diuji pada emulator Android.

Di Windows, target iOS tidak dapat dijalankan karena memerlukan macOS dan Xcode. Konfigurasi iOS device dan iOS Simulator Apple Silicon (`iosSimulatorArm64`) tetap tersedia untuk dibuka dan dijalankan pada Mac. Target simulator Intel (`iosX64`) tidak disertakan karena artifact Compose yang dipakai tidak menyediakan target tersebut.

## Menguji Gemini sungguhan

1. Buat API key melalui [Google AI Studio](https://aistudio.google.com/apikey).
2. Masukkan key sementara ke `GEMINI_API_KEY` di `composeApp/src/commonMain/kotlin/com/itera/pam/p9/ApiConfig.kt`.
3. Jalankan Latihan 1 dengan koneksi internet. Model bawaan `gemini-3.8-flash` (lihat [daftar model Gemini](https://ai.google.dev/gemini-api/docs/models)).
4. Sebelum commit, kembalikan nilai menjadi `YOUR_API_KEY_HERE`. Jangan mengirim API key ke GitHub; aplikasi mobile publik sebaiknya memanggil backend yang menyimpan key secara aman.

Latihan 2 dan 3 menggunakan `MockAiRepository`, sehingga hasilnya merupakan simulasi, bukan jawaban dari model sungguhan.

## Bukti Android

Menu P9:

![Menu P9](bukti-p9-menu.png)

Latihan 1 — form Gemini API (belum memakai key sungguhan):

![Latihan 1 Gemini API](bukti-p9-latihan1.png)

Latihan 2 — prompt berisi system instruction dan respons simulasi:

![Latihan 2 Prompt Engineering](bukti-p9-latihan2.png)

Latihan 3 — chat dengan pesan dan balasan simulasi:

![Latihan 3 Chat AI](bukti-p9-latihan3.png)

## Build

```powershell
.\gradlew.bat :composeApp:assembleDebug
```

Build Android telah sukses menggunakan JBR 25, AGP 9.1.1, Kotlin 2.4.20, Compose Multiplatform 1.12.1, dan Gradle 9.5.1.
