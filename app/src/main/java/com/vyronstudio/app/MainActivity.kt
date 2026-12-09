
package com.vyronstudio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080B12)
private val Panel = Color(0xFF141A24)
private val Silver = Color(0xFFC8D3E0)
private val Blue = Color(0xFF8FA9C8)
private val Muted = Color(0xFF8793A4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VyronStudioApp()
        }
    }
}

@Composable
fun VyronStudioApp() {
    var showNewProject by remember { mutableStateOf(false) }
    var projectName by remember { mutableStateOf("") }
    var selectedMedia by remember { mutableStateOf("") }
    val projects = remember { mutableStateListOf<String>() }

    val videoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedMedia = "Video selected successfully"
            if ("Video Project" !in projects) {
                projects.add("Video Project")
            }
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedMedia = "Photo selected successfully"
            if ("Photo Project" !in projects) {
                projects.add("Photo Project")
            }
        }
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp),
                contentPadding = PaddingValues(
                    top = 28.dp,
                    bottom = 36.dp
                )
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                "VYRON",
                                color = Silver,
                                fontSize = 27.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 3.sp
                            )
                            Text(
                                "STUDIO",
                                color = Blue,
                                fontSize = 12.sp,
                                letterSpacing = 6.sp
                            )
                        }

                        Text(
                            "⚙",
                            color = Silver,
                            fontSize = 26.sp
                        )
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "Create Beyond Limits.",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Your creativity starts here.",
                            color = Muted,
                            fontSize = 14.sp
                        )
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Panel
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(15.dp)
                        ) {
                            Text(
                                "START CREATING",
                                color = Blue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )

                            Text(
                                "Bring your ideas to life.",
                                color = Color.White,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Button(
                                onClick = {
                                    projectName = ""
                                    showNewProject = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(13.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Silver,
                                    contentColor = Background
                                )
                            ) {
                                Text(
                                    "＋  New Project",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(5.dp)
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        videoPicker.launch("video/*")
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("▶ Video", color = Silver)
                                }

                                OutlinedButton(
                                    onClick = {
                                        photoPicker.launch("image/*")
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("▧ Photo", color = Silver)
                                }
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionTitle("RECENT PROJECTS")

                        if (projects.isEmpty()) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Panel
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("▣", color = Blue, fontSize = 30.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        "No projects yet",
                                        color = Color.White,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        "Create your first video project.",
                                        color = Muted,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        } else {
                            projects.forEach { project ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Panel
                                    ),
                                    shape = RoundedCornerShape(13.dp)
                                ) {
                                    Text(
                                        "▶   $project",
                                        color = Silver,
                                        modifier = Modifier.padding(17.dp)
                                    )
                                }
                            }
                        }

                        if (selectedMedia.isNotEmpty()) {
                            Text(
                                selectedMedia,
                                color = Blue,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionTitle("EXPLORE")

                        FeatureCard(
                            "✦",
                            "Creative Templates",
                            "Discover ideas for your next video."
                        )

                        FeatureCard(
                            "♫",
                            "Audio Studio",
                            "Music, sound and voice tools."
                        )

                        FeatureCard(
                            "T",
                            "Text & Captions",
                            "Make your videos speak."
                        )

                        FeatureCard(
                            "◈",
                            "Visual Effects",
                            "Give your videos a unique look."
                        )
                    }
                }

                item {
                    Text(
                        "VYRON STUDIO  •  CREATE BEYOND LIMITS",
                        color = Muted,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    )
                }
            }
        }
    }

    if (showNewProject) {
        AlertDialog(
            onDismissRequest = { showNewProject = false },
            containerColor = Panel,
            title = {
                Text("Create New Project", color = Silver)
            },
            text = {
                Column {
                    Text(
                        "Give your project a name.",
                        color = Muted
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = projectName,
                        onValueChange = { projectName = it },
                        label = { Text("Project name") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (projectName.isNotBlank()) {
                            projects.add(projectName.trim())
                            showNewProject = false
                        }
                    }
                ) {
                    Text("Create", color = Blue)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showNewProject = false }
                ) {
                    Text("Cancel", color = Muted)
                }
            }
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        title,
        color = Silver,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 2.sp
    )
}

@Composable
fun FeatureCard(
    icon: String,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { },
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                icon,
                color = Blue,
                fontSize = 24.sp
            )
            Spacer(Modifier.width(15.dp))
            Column {
                Text(
                    title,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    description,
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
    }
}
