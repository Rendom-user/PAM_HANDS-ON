# Hands-on Pertemuan 8 — Platform Specific Code & Dependency Injection

Proyek Kotlin Multiplatform (KMP) + Compose Multiplatform untuk 3 latihan praktikum Pertemuan 8 (IF25-22017 — Pengembangan Aplikasi Mobile, ITERA), struktur sama seperti `P1 - Pengenalan MK dan Setup Environment - Hands-on/` (satu modul `composeApp` dengan `commonMain`/`androidMain`/`iosMain`/`desktopMain`).

Belum ada slide PDF untuk pertemuan ini — materi hands-on mengikuti starter yang tersedia: *expect/actual Pattern, Platform APIs, Permissions, Dependency Injection dengan Koin*.

## Capaian Pembelajaran

- Menerapkan pola `expect`/`actual` untuk mengakses API native (getar perangkat)
- Memeriksa status permission platform (contoh: izin kamera) secara multiplatform-aware
- Menerapkan Dependency Injection dengan Koin di proyek Kotlin Multiplatform
- Memahami keterbatasan sharing kode 100% — beberapa fitur tetap butuh implementasi khusus per platform

## Cara Menjalankan

1. Pastikan Android Studio + Kotlin Multiplatform plugin sudah terinstall (lihat `P1 - Pengenalan MK dan Setup Environment - Hands-on/README.md` jika belum pernah setup).
2. Buka folder **"P8 - Platform Specific Features - Hands-on"** ini di Android Studio (`File > Open`) sebagai proyek terpisah, tunggu Gradle sync selesai.
3. Pilih salah satu run configuration:
   - **Android** — pilih configuration `composeApp`, pilih emulator/device, klik ▶️ (atau `gradlew.bat :composeApp:installDebug`). Uji getar dan status izin di sini.
   - **iOS** *(khusus Mac + Xcode)* — target iOS dikonfigurasi di Gradle; proyek ini tidak menyertakan folder `iosApp/`. Untuk aplikasi iOS, buka atau buat proyek host KMP/Xcode dan gunakan framework dari target iOS.
   - **Desktop** — `gradlew.bat :composeApp:run`. Latihan getar menulis pesan no-op ke console; izin kamera memakai stub.
4. Pilih Latihan 1-3 dari menu.
5. Untuk izin kamera di Android, tombol memperbarui status; ubah izin lewat Settings aplikasi untuk melihat status berubah. Contoh ini hanya memeriksa izin, belum membuka kamera.

## Hasil Uji Android

- Build `:composeApp:assembleDebug` berhasil menggunakan Gradle 9.5.1 dan JDK 25.
- APK dijalankan di emulator Android Medium Phone API 35.
- Latihan 1 memanggil implementasi `actual` getar Android; emulator menjalankan alur tombol (haptic dapat berbeda di emulator).
- Latihan 2 menunjukkan status aktual izin kamera Android.
- Latihan 3 berhasil mengambil `GreetingRepository` dari Koin dan menampilkan greeting.

![Menu P8](bukti-p8-menu.png)

![Latihan 2 — status izin kamera](bukti-p8-permission.png)

![Latihan 3 — greeting dari repository Koin](bukti-p8-koin.png)

## Daftar Latihan

### 1. `Handson1Vibrate.kt` — expect/actual Lanjutan: Getar Perangkat
`vibrate()` dipanggil dari tombol dan implementasinya berbeda lewat expect/actual (Android: `Vibrator`/`VibratorManager`; iOS: `UIImpactFeedbackGenerator`; Desktop: no-op).

- **Konsep:** `expect`/`actual` untuk API native yang benar-benar berbeda per platform (bukan cuma string seperti di Pertemuan 1).
- **Simplifikasi:** Context Android diakses lewat `AndroidAppContext` (object global sederhana di-set dari `MainActivity`), bukan lewat DI — supaya contoh tetap fokus ke expect/actual. Pada aplikasi produksi sebaiknya pakai `Koin androidContext()` atau `expect class` dengan constructor injection.

### 2. `Handson2Permission.kt` — Permission Check (Platform-Aware)
`hasCameraPermission()` memeriksa **izin asli** di Android (`ContextCompat.checkSelfPermission`), tapi hanya stub `true` di iOS/Desktop. Tombol memperbarui status yang ditampilkan; permintaan izin runtime belum termasuk contoh ini.

- **Konsep:** Perbedaan model permission antar platform — Android punya runtime permission yang eksplisit, sementara contoh ini menyederhanakan iOS/Desktop.
- **Catatan:** Tombol "Simulasikan Minta Izin" sengaja tidak memanggil API request permission asli (`ActivityResultContracts`) supaya tetap sederhana.

### 3. `Handson3Di.kt` — Dependency Injection dengan Koin
`initKoin()` dan `appModule` (mendaftarkan `GreetingRepository`) dipanggil dari setiap entry point platform. UI mengambil instance lewat `koinInject<GreetingRepository>()` dan menampilkan greeting.

- **Konsep:** `module { single<T> { ... } }`, `startKoin`, `koinInject()` di Compose.
- **Versi:** Koin 4.2.2; seri ini mendukung Kotlin 2.x. [Catatan rilis resmi Koin](https://insert-koin.io/docs/support/releases/).

## Troubleshooting

| Error | Penyebab | Solusi |
|---|---|---|
| `NoBeanDefFoundException` / crash saat `koinInject()` | `koinInject()` dipanggil sebelum `initKoin()` dijalankan | Pastikan `initKoin()` dipanggil di `MainActivity`/`MainViewController`/`main.kt` **sebelum** `setContent`/`App()` |
| `KoinAppAlreadyStartedException` | `startKoin` dipanggil dua kali dalam satu proses (mis. Activity di-recreate) | Gunakan guard `if (GlobalContext.getOrNull() == null)` sebelum memanggil `initKoin()`, seperti di `MainActivity.kt` |
| Expect/actual mismatch (`... has no actual declaration ...`) | Signature fungsi `actual` tidak persis sama dengan `expect` di salah satu source set | Pastikan nama fungsi, parameter, dan return type `actual` identik dengan `expect fun` di `Platform.kt` |
| Aplikasi tidak bergetar di emulator Android | Beberapa emulator tidak mensimulasikan getar (haptics) | Uji di device fisik, atau anggap log/`Toast` sebagai bukti fungsi terpanggil |

## Sumber Pustaka

- [Kotlin Multiplatform — Expect/Actual Declarations](https://kotlinlang.org/docs/multiplatform-expect-actual.html)
- [Koin — Kotlin Multiplatform](https://insert-koin.io/docs/reference/koin-mp/kmp)
- [Koin — Compose Multiplatform](https://insert-koin.io/docs/reference/koin-compose/compose)
