package com.francoai.app

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

private val AppBackground = Color(0xFF0B1020)
private val CardBackground = Color(0xFF151D31)
private val Gold = Color(0xFFFFB547)
private val Muted = Color(0xFF9AA7BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FrancoAiApp()
        }
    }
}

@Composable
private fun FrancoAiApp() {
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var status by remember { mutableStateOf("Import a recorded MLBB match to begin.") }

    val videoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedVideo = uri
            status = "Video selected. Preview it below."
        }
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            background = AppBackground,
            surface = CardBackground,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(containerColor = AppBackground) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = Gold.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Movie,
                            contentDescription = "Franco AI",
                            tint = Gold,
                            modifier = Modifier.padding(12.dp).size(30.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "FRANCO AI",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Text(
                            text = "HOOK TRAINING LAB",
                            fontSize = 11.sp,
                            color = Muted,
                            letterSpacing = 2.sp
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Surface(
                        color = Color(0xFF183B32),
                        shape = RoundedCornerShape(30.dp)
                    ) {
                        Text(
                            text = "PHASE 1",
                            color = Color(0xFF70E0B4),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        )
                    }
                }

                Surface(color = CardBackground, shape = RoundedCornerShape(22.dp)) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("Gameplay Analysis", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Import a recorded Mobile Legends match for review.",
                            fontSize = 13.sp,
                            color = Muted
                        )
                        Button(
                            onClick = { videoPicker.launch(arrayOf("video/*")) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.VideoLibrary, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Import Gameplay Video")
                        }

                        selectedVideo?.let { uri ->
                            VideoPreview(uri = uri)
                        } ?: Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .background(Color(0xFF0D1425), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Gold,
                                    modifier = Modifier.size(44.dp)
                                )
                                Spacer(Modifier.height(8.dp))
                                Text("No gameplay video selected", color = Muted, fontSize = 12.sp)
                            }
                        }

                        Text(status, color = Gold, fontSize = 12.sp)
                    }
                }

                Text(
                    "AI WORKSPACE",
                    color = Muted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeatureCard("Enemy Tracking", "Automatic detection — next phase", Modifier.weight(1f))
                    FeatureCard("Hook Prediction", "Future landing point — planned", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeatureCard("Movement Analysis", "Opponent movement patterns", Modifier.weight(1f))
                    FeatureCard("Training Stats", "Accuracy and performance", Modifier.weight(1f))
                }

                Surface(color = CardBackground, shape = RoundedCornerShape(18.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Analytics, contentDescription = null, tint = Gold)
                        Spacer(Modifier.width(12.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Text("Phase 1 status", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(
                                "This starter imports and previews recorded video. Automatic enemy detection and movement prediction are not implemented yet.",
                                color = Muted,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Text(
                    "FRANCO AI • TRAIN SMARTER",
                    color = Muted,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = CardBackground, shape = RoundedCornerShape(16.dp)) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun VideoPreview(uri: Uri) {
    AndroidView(
        factory = { context ->
            VideoView(context).apply {
                val controller = MediaController(context)
                controller.setAnchorView(this)
                setMediaController(controller)
                setVideoURI(uri)
            }
        },
        update = { view ->
            if (view.tag != uri) {
                view.tag = uri
                view.setVideoURI(uri)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    )
}
