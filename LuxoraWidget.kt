package com.luxora.widgetstudio

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LuxoraWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val saved = context.getSharedPreferences("luxora", Context.MODE_PRIVATE)
        val parts = (saved.getString("widget_style", "LUXURY CLOCK|CHAMPAGNE") ?: "LUXURY CLOCK|CHAMPAGNE").split("|")
        val style = parts.getOrElse(0) { "LUXURY CLOCK" }
        val accentName = parts.getOrElse(1) { "CHAMPAGNE" }
        val accent = when (accentName) {
            "VIOLET" -> Color(0xFFB49AFF)
            "ICE" -> Color(0xFF9EDDE8)
            "ROSE" -> Color(0xFFE9A6B8)
            else -> Color(0xFFD9B978)
        }
        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val date = SimpleDateFormat("EEEE  •  dd MMMM", Locale.getDefault()).format(Date()).uppercase(Locale.getDefault())
        provideContent {
            Column(
                modifier = GlanceModifier.fillMaxSize().background(Color(0xFF17171D)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (style) {
                    "DAILY FOCUS" -> {
                        Text("TODAY'S FOCUS", style = TextStyle(color = ColorProvider(accent), fontSize = 11.sp, fontWeight = FontWeight.Bold))
                        Spacer(GlanceModifier.height(8.dp))
                        Text("One thing at a time.", style = TextStyle(color = ColorProvider(Color.White), fontSize = 20.sp, fontWeight = FontWeight.Medium))
                        Spacer(GlanceModifier.height(5.dp))
                        Text(date, style = TextStyle(color = ColorProvider(Color(0xFFB8B5AE)), fontSize = 9.sp))
                    }
                    "MOTIVATION" -> {
                        Text("A NOTE TO SELF", style = TextStyle(color = ColorProvider(accent), fontSize = 10.sp, fontWeight = FontWeight.Bold))
                        Spacer(GlanceModifier.height(8.dp))
                        Text("Make today count.", style = TextStyle(color = ColorProvider(Color.White), fontSize = 21.sp, fontWeight = FontWeight.Medium))
                        Spacer(GlanceModifier.height(5.dp))
                        Text("Small steps. Big changes.", style = TextStyle(color = ColorProvider(Color(0xFFB8B5AE)), fontSize = 10.sp))
                    }
                    else -> {
                        Text(time, style = TextStyle(color = ColorProvider(accent), fontSize = 38.sp, fontWeight = FontWeight.Normal))
                        Spacer(GlanceModifier.height(4.dp))
                        Text(date, style = TextStyle(color = ColorProvider(Color.White), fontSize = 9.sp, fontWeight = FontWeight.Medium))
                        Spacer(GlanceModifier.height(4.dp))
                        Text("L U X O R A", style = TextStyle(color = ColorProvider(Color(0xFF9A968E)), fontSize = 8.sp))
                    }
                }
            }
        }
    }
}

class LuxoraWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = LuxoraWidget()
}
