# Hands-on Pertemuan 10 — Testing dan Dependency Injection

Proyek KMP + Compose Multiplatform untuk latihan unit testing dan Koin DI. Karena materi utamanya pengujian, pekerjaan inti berada di `composeApp/src/commonTest/`; layar Compose hanya memberi petunjuk file latihan.

## Latihan

1. **Unit test Counter** — pola Arrange-Act-Assert untuk `increment`, batas bawah `decrement`, dan `reset`.
2. **Test double waktu** — `FakeClockProvider` mendelegasikan `TimeSource` ke `TestTimeSource`, sehingga durasi sesi dapat diuji secara deterministik.
3. **Koin DI** — pastikan `Counter` dan `SessionLogger` dapat di-resolve dari `appModule` memakai `KoinTest`.

## Menjalankan

Buka folder ini di Android Studio dan pilih konfigurasi `composeApp` untuk menjalankan layar petunjuk pada Android. Di desktop, jalankan `./gradlew :composeApp:run`.

Jalankan unit test JVM/Desktop melalui terminal:

```powershell
.\gradlew.bat :composeApp:desktopTest
```

## Hasil verifikasi

- `:composeApp:desktopTest` — berhasil; semua test `commonTest` berjalan di target JVM.
- `:composeApp:assembleDebug` — berhasil.
- Aplikasi Android — berhasil dipasang dan dibuka pada emulator; layar menampilkan menu tiga latihan.
- iOS tidak diuji dari Windows karena build/run memerlukan macOS dan Xcode. Target iOS device dan simulator Apple Silicon tetap ada; target simulator Intel (`iosX64`) tidak disertakan karena dependency Compose yang digunakan tidak menerbitkan artifact untuk target tersebut.

## Bukti Android

![Menu Hands-on P10 di emulator Android](bukti-p10-menu.png)

## Konfigurasi proyek

Gradle wrapper dan versi toolchain diselaraskan dengan setup lokal: Gradle 9.5.1, AGP 9.1.1, Kotlin 2.4.20, Compose Multiplatform 1.12.1, dan compileSdk 37. Untuk kompatibilitas AGP 9 dengan plugin KMP yang dipakai proyek latihan ini, `android.builtInKotlin=false` dan `android.newDsl=false` disetel di `gradle.properties`.
