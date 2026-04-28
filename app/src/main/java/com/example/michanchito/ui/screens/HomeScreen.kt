package com.example.michanchito.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.michanchito.ui.theme.*

@Composable
fun HomeScreen(onAddClick: () -> Unit) {
    var totalBalance by remember { mutableDoubleStateOf(25.50) }
    val scrollState = rememberScrollState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    0.0f to Color(0xFFF9F6F5),
                    1.0f to Color(0xFFEAE8E7)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Header (TopAppBar)
            Surface(
                color = Color(0xFFFFD709),
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            ) {
                Row(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(48.dp),
                            shape = CircleShape,
                            border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                            color = Color.White
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAQC_YzJUbuVX1-w9Ssq-2rHKZtAJRIje_nicIuAlqEAEEUc-ER6NkRhZkMGJ1UsGruq6PDJREapcM0U3aEuyF9FBxTTKQf971hA1377E-uKmRolUDgUlZqIpAXcn229ro7w7fOFD5xBy8n5WXE9W9KBptUTNLxwsuvGfaMNfwYiwS69O8qmUMPs7XJeB5zaLTIZRyMIN9wOhd9ssKgmrkmwjyeb8vdmXl7YosrmAiqSkPcP04Ze3XlZcC0NAYhLqGos5FvQGinIgM",
                                contentDescription = "Avatar",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                        Text(
                            text = "¡Hola, Mateo!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notificaciones",
                        tint = Color.White,
                        modifier = Modifier
                            .size(28.dp)
                            .clickable { }
                    )
                }
            }

            // Main Content
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Speech Bubble
                Box(
                    contentAlignment = Alignment.BottomCenter,
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            color = Color.White,
                            shape = RoundedCornerShape(99.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x26000000)), // outline-variant/15
                        ) {
                            Text(
                                text = "¡Hoy hemos ahorrado mucho!",
                                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                                fontWeight = FontWeight.Bold,
                                color = StitchSecondary,
                                fontSize = 18.sp
                            )
                        }
                        // Triangle
                        Box(
                            modifier = Modifier
                                .offset(y = (-8).dp)
                                .size(16.dp)
                                .rotate(45f)
                                .background(Color.White)
                                .border(1.dp, Color(0x26000000), RoundedCornerShape(0.dp))
                        )
                    }
                }

                // Piggy Card
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(1.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Decorative Glow Background
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(StitchPrimaryContainer.copy(alpha = 0.2f), Color.Transparent)
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .padding(32.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Main Character: Chanchito with sunglasses
                            Box(
                                modifier = Modifier
                                    .size(256.dp)
                                    .padding(bottom = 24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncImage(
                                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuCkyUE4nL9oZ4b2kn6ISuCMqDCbyGi03bqnmG-1hgEeKE5CtrbiuKc4Qg60jcSorsy4ADxwjGgF7Xfhf_pmZdLsnxfo39OZPvB-hu5Llja2DZaGiJhAAXi0hLFGqunjnYOo4vfhJ0fGVGgqHY5At-LycjBR6cxHGYL-RB3s0EihUSHGhXfUxo8dpBNcpNJY6O9lPbF4rImkrNBH8mgDFt7oe1vvv44ho73GFYeoJnMtQKlOedCcaD3_lf6SsidUJLBLM1i1BKBXLbo",
                                    contentDescription = "Chanchito con lentes",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Fit
                                )
                                
                                // Crown overlay
                                val infiniteTransition = rememberInfiniteTransition(label = "crown")
                                val crownBounce by infiniteTransition.animateFloat(
                                    initialValue = 0f,
                                    targetValue = -10f,
                                    animationSpec = infiniteRepeatable(
                                        animation = tween(1500, easing = FastOutSlowInEasing),
                                        repeatMode = RepeatMode.Reverse
                                    ),
                                    label = "bounce"
                                )
                                
                                Icon(
                                    imageVector = Icons.Default.WorkspacePremium,
                                    contentDescription = null,
                                    tint = Color(0xFFFFD709),
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .offset(y = (-16).dp + crownBounce.dp)
                                        .size(80.dp)
                                )
                            }

                            // Balance Content
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "SALDO TOTAL",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = StitchOnSurfaceVariant,
                                    letterSpacing = 2.sp
                                )
                                Text(
                                    text = "S/ ${String.format("%.2f", totalBalance)}",
                                    fontSize = 60.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = StitchPrimary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Goal Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = StitchTertiaryContainer.copy(alpha = 0.3f)
                ) {
                    Row(
                        modifier = Modifier.padding(24.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(64.dp),
                            shape = CircleShape,
                            color = StitchTertiaryContainer
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.MilitaryTech,
                                    contentDescription = null,
                                    tint = Color(0xFF5E4E00), // tertiary-dim
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "PRÓXIMO LOGRO",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF665500), // on-tertiary-fixed-variant
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Súper Ahorrador",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = StitchOnTertiaryContainer
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(100.dp)) // Padding for FAB and BottomNav
            }
        }

        // Coin Drop FAB
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 100.dp)
        ) {
            Surface(
            modifier = Modifier
                .size(80.dp)
                .clickable { onAddClick() },
            shape = CircleShape,
                color = Color.Transparent,
                border = androidx.compose.foundation.BorderStroke(4.dp, Color.White),
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(StitchPrimary, StitchPrimaryContainer)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Añadir",
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }
            // Yellow dot
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(24.dp)
                    .offset(x = 4.dp, y = (-4).dp),
                shape = CircleShape,
                color = StitchTertiaryContainer,
                border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                shadowElevation = 2.dp
            ) {}
        }
    }
}
