
package com.milad.client
import androidx.compose.ui.platform.LocalContext
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBlue = Color(0xFF071426)
private val PanelBlue = Color(0xFF10243D)
private val AccentBlue = Color(0xFF36A9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiladClientApp()
        }
    }
}

@Composable
fun MiladClientApp() {
    val context = LocalContext.current
    var page by remember { mutableStateOf("Home") }

    val features = listOf(
        "TNT Timer",
        "Aspect Ratio",
        "Keystrokes",
        "Reach Display",
        "Zoom",
        "Toggle Sprint",
        "Armor HUD",
        "Fast Inventory",
        "Hitboxes",
        "FPS Counter",
        "CPS Counter",
        "Block Outline",
        "Pack Changer",
        "Quick Drop",
        "View Model",
        "Swing Animation"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = DarkBlue,
            surface = PanelBlue,
            primary = AccentBlue
        )
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .background(DarkBlue)
                .padding(16.dp)
        ) {
            Text(
                "MILAD CLIENT",
                color = AccentBlue,
                fontSize = 27.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "MINECRAFT BEDROCK CLIENT",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Home", "Features", "HUD", "Packs").forEach {
                    Button(onClick = { page = it }) {
                        Text(it)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            when (page) {
                "Home" -> {
                    Text(
                        "Welcome to Milad Client!",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Your Minecraft Bedrock companion.",
                        color = Color.LightGray
                    )
                Spacer(Modifier.height(24.dp))

Button(
    onClick = {
        val intent = context.packageManager
            .getLaunchIntentForPackage("com.mojang.minecraftpe")

        if (intent != null) {
            context.startActivity(intent)
        } else {
            Toast.makeText(
                context
                "Minecraft не найден!",
                Toast.LENGTH_SHORT
            ).show()
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("▶ PLAY", fontSize = 22.sp)
}
}

                "Features" -> {
                    Text(
                        "CLIENT FEATURES",
                        color = AccentBlue,
                        fontWeight = FontWeight.Bold
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(features) { feature ->
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = PanelBlue
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    feature,
                                    color = Color.White,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }

                "HUD" -> {
                    Text(
                        "HUD EDITOR",
                        color = AccentBlue,
                        fontSize = 22.sp
                    )
                    Text(
                        "9-slot HUD editor — coming soon",
                        color = Color.White
                    )
                }

                "Packs" -> {
                    Text(
                        "PACK MANAGER",
                        color = AccentBlue,
                        fontSize = 22.sp
                    )
                    Text(
                        "Texture packs, skins and addons",
                        color = Color.White
                    )
                }
            }
        }
    }
}
