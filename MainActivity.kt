package com.luxora.widgetstudio

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.appwidget.GlanceAppWidgetManager
import kotlinx.coroutines.launch

private val Ink = Color(0xFF101014)
private val Panel = Color(0xFF1B1B22)
private val Gold = Color(0xFFD9B978)
private val Muted = Color(0xFFAAA7A0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Ink, surface = Panel, primary = Gold,
                onBackground = Color.White, onSurface = Color.White
            )) {
                LuxoraHome(
                    onAddWidget = { style -> addWidget(style) }
                )
            }
        }
    }

    private suspend fun addWidget(style: String): Boolean {
        getSharedPreferences("luxora", MODE_PRIVATE).edit().putString("widget_style", style).apply()
        val manager = AppWidgetManager.getInstance(this)
        val provider = ComponentName(this, LuxoraWidgetReceiver::class.java)
        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O && manager.isRequestPinAppWidgetSupported) {
            manager.requestPinAppWidget(provider, null, null)
        } else {
            false
        }
    }
}

@Composable
private fun LuxoraHome(onAddWidget: suspend (String) -> Boolean) {
    var selected by remember { mutableStateOf("LUXURY CLOCK") }
    var accent by remember { mutableStateOf("CHAMPAGNE") }
    var notice by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val accents = mapOf("CHAMPAGNE" to Gold, "VIOLET" to Color(0xFFB49AFF), "ICE" to Color(0xFF9EDDE8), "ROSE" to Color(0xFFE9A6B8))
    val selectedColor = accents[accent] ?: Gold

    Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("L U X O R A", color = Gold, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("WIDGET STUDIO", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
                Box(Modifier.size(44.dp).border(1.dp, Gold.copy(alpha = .65f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Text("L", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Light)
                }
            }

            Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF29231B), Color(0xFF17171D))), RoundedCornerShape(26.dp)).padding(20.dp)) {
                Text("YOUR HOME SCREEN, REIMAGINED", color = Gold, fontSize = 10.sp, letterSpacing = 1.7.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(14.dp))
                Text("Design a look\nthat feels like you.", color = Color.White, fontSize = 29.sp, lineHeight = 35.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Create it here. Place it on your Android home screen.", color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle("01  CHOOSE YOUR WIDGET")
                val options = listOf("LUXURY CLOCK", "DAILY FOCUS", "MOTIVATION")
                options.forEach { option ->
                    Row(
                        Modifier.fillMaxWidth().background(if (selected == option) Color(0xFF29251E) else Panel, RoundedCornerShape(16.dp))
                            .border(1.dp, if (selected == option) Gold else Color(0xFF303039), RoundedCornerShape(16.dp))
                            .clickable { selected = option }.padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(38.dp).background(Color(0xFF303039), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                            Text(when(option) { "LUXURY CLOCK" -> "◷"; "DAILY FOCUS" -> "◎"; else -> "✦" }, color = Gold, fontSize = 20.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(option, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text(when(option) { "LUXURY CLOCK" -> "Time and date"; "DAILY FOCUS" -> "A calm daily reminder"; else -> "An uplifting daily message" }, color = Muted, fontSize = 11.sp)
                        }
                        RadioButton(selected == option, onClick = { selected = option }, colors = RadioButtonDefaults.colors(selectedColor = Gold, unselectedColor = Muted))
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionTitle("02  SELECT YOUR ACCENT")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    accents.forEach { (name, color) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { accent = name }) {
                            Box(Modifier.size(38.dp).background(color, RoundedCornerShape(13.dp)).then(if (accent == name) Modifier.border(2.dp, Color.White, RoundedCornerShape(13.dp)) else Modifier))
                            Spacer(Modifier.height(5.dp))
                            Text(name, color = if (accent == name) Color.White else Muted, fontSize = 8.sp, letterSpacing = .5.sp)
                        }
                    }
                }
            }

            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                SectionTitle("LIVE PREVIEW")
                Spacer(Modifier.height(14.dp))
                Box(Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color(0xFF282832), Color(0xFF111116))), RoundedCornerShape(20.dp)).padding(20.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${if (selected == "LUXURY CLOCK") "09:41" else if (selected == "DAILY FOCUS") "FOCUS" else "TODAY"}", color = selectedColor, fontSize = if (selected == "LUXURY CLOCK") 43.sp else 27.sp, fontWeight = FontWeight.Light, letterSpacing = 2.sp)
                        Spacer(Modifier.height(5.dp))
                        Text(when(selected) { "LUXURY CLOCK" -> "MONDAY  •  07 DECEMBER"; "DAILY FOCUS" -> "ONE THING AT A TIME"; else -> "MAKE TODAY COUNT." }, color = Color.White.copy(alpha = .85f), fontSize = 9.sp, letterSpacing = 1.2.sp)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Preview is illustrative. Your installed widget uses live device information where supported.", color = Muted, fontSize = 10.sp)
            }

            Button(
                onClick = {
                    scope.launch {
                        val pinned = onAddWidget("$selected|$accent")
                        notice = if (pinned) "Android has opened the add-widget confirmation. Choose a home-screen position to finish." else "Widget pinning isn't available on this launcher. Add LUXORA Widget from your home screen's Widgets menu instead."
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
            ) {
                Text("ADD TO HOME SCREEN  →", fontWeight = FontWeight.Bold, letterSpacing = .7.sp)
            }
            if (notice.isNotBlank()) Text(notice, color = Gold, fontSize = 12.sp, lineHeight = 17.sp)
            Text("LUXORA • MADE FOR YOUR EVERYDAY", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 18.dp))
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
}
