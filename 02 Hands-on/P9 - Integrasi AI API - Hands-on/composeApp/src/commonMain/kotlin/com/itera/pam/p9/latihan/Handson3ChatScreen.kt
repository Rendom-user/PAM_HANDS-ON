package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import com.itera.pam.p9.MockAiRepository
import kotlinx.coroutines.launch

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val repository = remember { MockAiRepository() }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Hands-on 3: Chat AI (mode simulasi)")
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { message ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Text(if (message.isUser) "Kamu: ${message.text}" else "AI: ${message.text}")
                }
            }
        }
        if (isLoading) CircularProgressIndicator()
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pesan") }, modifier = Modifier.weight(1f), enabled = !isLoading)
            Button(onClick = {
                val question = input.trim()
                if (question.isNotEmpty() && !isLoading) {
                    messages = messages + ChatMessage(isUser = true, text = question)
                    input = ""
                    isLoading = true
                    scope.launch {
                        val reply = repository.ask(question).getOrElse { "Gagal: ${it.message}" }
                        messages = messages + ChatMessage(isUser = false, text = reply)
                        isLoading = false
                        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
                    }
                }
            }, enabled = input.isNotBlank() && !isLoading) { Text("Kirim") }
        }
    }
}
