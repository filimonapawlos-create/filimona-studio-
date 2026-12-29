package com.filimonastudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import org.json.JSONObject

private val Ink = Color(0xFF17251F)
private val Forest = Color(0xFF244B3C)
private val Gold = Color(0xFFC59A45)
private val Paper = Color(0xFFF7F3E9)
private val Muted = Color(0xFF68766D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FilimonaApp() }
    }
}

@Composable
fun FilimonaApp() {
    var language by remember { mutableStateOf("አማርኛ") }
    var category by remember { mutableStateOf("ፊልም ስክሪፕት") }
    var prompt by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val isEnglish = language == "English"
    val title = if (isEnglish) "Create with purpose." else if (language == "ትግርኛ") "ብዕላማ ፍጠር።" else "በዓላማ ፍጠር።"

    MaterialTheme(colorScheme = lightColorScheme(
        primary = Forest, secondary = Gold, background = Paper, surface = Color.White,
        onPrimary = Color.White, onBackground = Ink, onSurface = Ink
    )) {
        Column(Modifier.fillMaxSize().background(Paper)) {
            Column(Modifier.fillMaxWidth().background(Ink).padding(horizontal = 22.dp, vertical = 22.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.owner_portrait),
                        contentDescription = "መምህር ፊሊሞና ሕይወት በልዩ (ጳውሎስ)",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(76.dp).clip(CircleShape).border(2.dp, Gold, CircleShape)
                    )
                    Spacer(Modifier.width(13.dp))
                    Column {
                        Text("FILIMONA STUDIO", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, letterSpacing = 1.sp)
                        Text("FOUNDED BY FILIMONA PAWLOS", color = Gold, fontSize = 9.sp, letterSpacing = 1.sp)
                    }
                }
                Spacer(Modifier.height(15.dp))
                Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Text("ART • CULTURE • STORYTELLING", color = Gold, fontSize = 11.sp, letterSpacing = 2.sp)
                Spacer(Modifier.height(12.dp))
                Text("ባለቤት / Owner: መምህር ፊሊሞና ሕይወት በልዩ (ጳውሎስ)", color = Color(0xFFE5E1D6), fontSize = 12.sp)
            }
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(18.dp)) {
                Text(if (isEnglish) "Choose language" else "ቋንቋ ይምረጡ", fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("አማርኛ", "English", "ትግርኛ").forEach { lang ->
                        FilterChip(selected = language == lang, onClick = { language = lang }, label = { Text(lang) })
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text(if (isEnglish) "What are we creating today?" else "ዛሬ ምን እንፍጠር?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(10.dp))
                val types = listOf("ፊልም ስክሪፕት", "ቲያትር", "ውይይት", "የታሪክ ስክሪፕት")
                types.forEachIndexed { i, item ->
                    val icons = listOf(Icons.Default.Movie, Icons.Default.HistoryEdu, Icons.Default.Chat, Icons.Default.AutoAwesome)
                    Card(
                        onClick = { category = item },
                        colors = CardDefaults.cardColors(containerColor = if (category == item) Forest else Color.White),
                        shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(icons[i], null, tint = if (category == item) Gold else Forest)
                            Spacer(Modifier.width(12.dp))
                            Text(item, color = if (category == item) Color.White else Ink, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.weight(1f))
                            if (category == item) Text("✓", color = Gold, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text(if (isEnglish) "Your idea" else "ሀሳብዎን ያስገቡ", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(if (isEnglish) "Quick ideas" else "ፈጣን የሀሳብ ምሳሌዎች", color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(7.dp), modifier = Modifier.fillMaxWidth()) {
                    listOf(
                        if (isEnglish) "Inspiring story" else "አነቃቂ ታሪክ",
                        if (isEnglish) "Historical drama" else "ታሪካዊ ድራማ",
                        if (isEnglish) "Family dialogue" else "የቤተሰብ ውይይት"
                    ).forEach { idea ->
                        SuggestionChip(onClick = { prompt = idea }, label = { Text(idea, fontSize = 10.sp) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = prompt, onValueChange = { prompt = it },
                    modifier = Modifier.fillMaxWidth(), minLines = 4,
                    placeholder = { Text(if (isEnglish) "Describe the story, characters, setting and mood..." else "የታሪኩን ሀሳብ፣ ገጸ-ባህሪያት፣ ቦታና ስሜት ይግለጹ...") },
                    shape = RoundedCornerShape(16.dp)
                )
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = {
                        if (prompt.isNotBlank() && !loading) {
                            loading = true; result = ""
                            scope.launch {
                                result = try { AiClient.generate(language, category, prompt) }
                                catch (e: Exception) { "AI ግንኙነት አልተሳካም። Backend URL እና የኢንተርኔት ግንኙነት ያረጋግጡ።\n${e.message ?: ""}" }
                                loading = false
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(15.dp), enabled = prompt.isNotBlank() && !loading
                ) {
                    if (loading) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    else { Icon(Icons.Default.AutoAwesome, null); Spacer(Modifier.width(8.dp)); Text(if (isEnglish) "GENERATE WITH AI" else "በ AI ፍጠር", fontWeight = FontWeight.Bold) }
                }
                if (result.isNotBlank()) {
                    Spacer(Modifier.height(20.dp))
                    Text("የተፈጠረ ውጤት", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text(result, lineHeight = 23.sp)
                            Spacer(Modifier.height(12.dp))
                            OutlinedButton(onClick = { clipboard.setText(AnnotatedString(result)) }) {
                                Text(if (isEnglish) "Copy script" else "ውጤቱን ኮፒ አድርግ")
                            }
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("“ታሪክን በጥበብ፣ ባህልን በፈጠራ።”", color = Forest, fontWeight = FontWeight.SemiBold)
            }
            Text("FILIMONA STUDIO  •  © 2026", modifier = Modifier.fillMaxWidth().background(Color.White).padding(12.dp), color = Muted, fontSize = 11.sp)
        }
    }
}

object AiClient {
    // Replace with your deployed HTTPS backend address. Never put an AI secret key in the APK.
    private const val API_URL = "https://YOUR-DOMAIN.example/api/generate"
    suspend fun generate(language: String, category: String, prompt: String): String = withContext(Dispatchers.IO) {
        val conn = (URL(API_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"; connectTimeout = 20000; readTimeout = 60000
            doOutput = true; setRequestProperty("Content-Type", "application/json")
        }
        try {
            val body = JSONObject().put("language", language).put("category", category).put("prompt", prompt).toString()
            conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
            val stream = if (conn.responseCode in 200..299) conn.inputStream else conn.errorStream
            val response = stream.bufferedReader().use { it.readText() }
            if (conn.responseCode !in 200..299) error("Server error ${conn.responseCode}: $response")
            JSONObject(response).optString("text", "ምንም ውጤት አልተገኘም።")
        } finally { conn.disconnect() }
    }
}
