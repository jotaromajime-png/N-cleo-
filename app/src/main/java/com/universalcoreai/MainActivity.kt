package com.universalcoreai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class ChatMessage(val role: String, val text: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ChatScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChatScreen() {
    val messages = remember {
        mutableStateListOf(ChatMessage("assistant", "UNIVERSAL CORE AI listo. Escribe una orden. La ejecución de acciones requiere un backend conectado y permisos configurados."))
    }
    var draft by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("Backend: no verificado") }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("UNIVERSAL CORE AI") })
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(12.dp)
        ) {
            Text(status, style = MaterialTheme.typography.labelSmall)
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                state = listState,
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(messages) { message ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (message.role == "user")
                                MaterialTheme.colorScheme.secondaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(if (message.role == "user") "Tú" else "CORE AI", style = MaterialTheme.typography.labelMedium)
                            Text(message.text)
                        }
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Escribe una orden…") },
                    enabled = !busy,
                    maxLines = 4
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    enabled = draft.isNotBlank() && !busy,
                    onClick = {
                        val command = draft.trim()
                        draft = ""
                        messages.add(ChatMessage("user", command))
                        busy = true
                        status = "Procesando orden…"
                        scope.launch {
                            val result = withContext(Dispatchers.IO) { sendCommand(command, messages.toList()) }
                            messages.add(ChatMessage("assistant", result.first))
                            status = result.second
                            busy = false
                        }
                    }
                ) { Text(if (busy) "…" else "Enviar") }
            }
        }
    }
}

private fun sendCommand(command: String, history: List<ChatMessage>): Pair<String, String> {
    val endpoint = BuildConfig.CORE_API_URL.trim()
    if (endpoint.isBlank() || endpoint.contains("YOUR_BACKEND")) {
        return "La interfaz está lista, pero falta configurar CORE_API_URL con la URL HTTPS del backend agente. No ejecutaré acciones localmente sin ese servicio." to "Backend: falta configuración"
    }
    var connection: HttpURLConnection? = null
    return try {
        connection = (URL(endpoint).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = 15000
            readTimeout = 60000
            doOutput = true
            setRequestProperty("Content-Type", "application/json; charset=utf-8")
        }
        val historyJson = JSONArray()
        history.dropLast(1).takeLast(20).forEach { item ->
            historyJson.put(JSONObject().put("role", item.role).put("content", item.text))
        }
        val body = JSONObject()
            .put("message", command)
            .put("history", historyJson)
            .put("client", "android")
        connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
        val code = connection.responseCode
        val stream = if (code in 200..299) connection.inputStream else connection.errorStream
        val response = stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        if (code !in 200..299) {
            "El backend respondió HTTP $code. Detalle: $response" to "Backend: error HTTP $code"
        } else {
            val json = JSONObject(response)
            val reply = json.optString("reply", json.optString("message", "Respuesta recibida sin campo reply."))
            val actionState = json.optString("execution_status", "respuesta")
            reply to "Backend: conectado · estado: $actionState"
        }
    } catch (e: Exception) {
        "No se pudo conectar al backend: ${e.localizedMessage ?: "error desconocido"}. Verifica URL, conexión y servicio." to "Backend: conexión fallida"
    } finally {
        connection?.disconnect()
    }
}
