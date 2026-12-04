package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.AiRepository
import com.itera.pam.p9.GEMINI_API_KEY
import com.itera.pam.p9.GEMINI_BASE_URL
import com.itera.pam.p9.GEMINI_MODEL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class GeminiPart(val text: String)

@Serializable
data class GeminiContent(val parts: List<GeminiPart>)

@Serializable
data class GeminiRequest(val contents: List<GeminiContent>)

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

class RealAiRepository(
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
    }
) : AiRepository {
    override suspend fun ask(prompt: String): Result<String> {
        if (GEMINI_API_KEY == "YOUR_API_KEY_HERE") {
            return Result.failure(IllegalStateException("Isi API key lokal terlebih dahulu; jangan commit API key."))
        }
        if (prompt.isBlank()) return Result.failure(IllegalArgumentException("Pertanyaan tidak boleh kosong."))

        return runCatching {
            val requestBody = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(prompt)))))
            val response = client.post("$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent") {
                header("x-goog-api-key", GEMINI_API_KEY)
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }
            response.body<GeminiResponse>().candidates
                ?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?.takeIf(String::isNotBlank)
                ?: error("Gemini tidak mengembalikan jawaban (mungkin terkena safety filter).")
        }
    }
}

@Composable
fun Handson1Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("Belum ada jawaban.") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepository() }

    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Hands-on 1: Panggil Gemini API")
        Text("Perlu API key lokal untuk permintaan sungguhan. Placeholder ditolak dengan pesan aman.")
        OutlinedTextField(input, { input = it }, label = { Text("Pertanyaan") }, modifier = Modifier.fillMaxWidth(), enabled = !isLoading)
        Button(onClick = {
            scope.launch {
                isLoading = true
                result = repository.ask(input).fold({ it }, { "Error: ${it.message}" })
                isLoading = false
            }
        }, enabled = input.isNotBlank() && !isLoading) { Text(if (isLoading) "Meminta jawaban…" else "Tanya AI sungguhan") }
        Text(result)
    }
}
