package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Latihan pertemuan ini dikerjakan lewat unit test di commonTest, bukan UI.
@Composable
fun Handson1Screen() {
    Column(Modifier.padding(16.dp)) {
        Text("Hands-on 1: Unit Test Counter")
        Text("Test Counter.increment(), decrement() pada batas nol, dan reset().")
        Text("File: composeApp/src/commonTest/kotlin/com/itera/pam/p10/latihan/CounterTest.kt")
        Text("Jalankan: ./gradlew :composeApp:desktopTest")
    }
}

@Composable
fun Handson2Screen() {
    Column(Modifier.padding(16.dp)) {
        Text("Hands-on 2: Fake ClockProvider")
        Text("Test durasi sesi secara deterministik dengan TestTimeSource dan delegasi TimeSource.")
        Text("File: composeApp/src/commonTest/kotlin/com/itera/pam/p10/latihan/SessionLoggerTest.kt")
    }
}

@Composable
fun Handson3Screen() {
    Column(Modifier.padding(16.dp)) {
        Text("Hands-on 3: Verifikasi modul Koin")
        Text("Resolusi Counter dan SessionLogger diuji dari appModule dengan KoinTest.")
        Text("File: composeApp/src/commonTest/kotlin/com/itera/pam/p10/latihan/KoinModuleTest.kt")
    }
}
