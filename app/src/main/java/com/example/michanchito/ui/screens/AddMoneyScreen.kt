package com.example.michanchito.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michanchito.ui.theme.*
import androidx.compose.ui.text.style.TextAlign
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale

@Composable
fun AddMoneyScreen(onBack: () -> Unit) {
    var amountToAdd by remember { mutableDoubleStateOf(0.0) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StitchSurface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Navigation Bar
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
                            modifier = Modifier.size(40.dp),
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
                    
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                
                    // Title Section
                    Text(
                        text = "¿Cuánto vamos a ahorrar hoy?",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = StitchOnSurface,
                        textAlign = TextAlign.Center,
                        lineHeight = 38.sp
                    )
                Text(
                    text = "¡Toca las monedas para guardarlas!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = StitchOnSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Piggy Bank Interaction Zone
                Box(
                    modifier = Modifier
                        .size(320.dp)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Decorative Glow
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.radialGradient(
                                    listOf(StitchPrimaryContainer.copy(alpha = 0.2f), Color.Transparent)
                                ),
                                shape = CircleShape
                            )
                    )
                    
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Dynamic Counter Container
                        val infiniteTransition = rememberInfiniteTransition(label = "counter")
                        val counterBounce by infiniteTransition.animateFloat(
                            initialValue = 0f,
                            targetValue = -10f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1000, easing = FastOutSlowInEasing),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "bounce"
                        )
                        
                        Surface(
                            modifier = Modifier
                                .offset(y = counterBounce.dp)
                                .shadow(12.dp, RoundedCornerShape(16.dp))
                                .border(4.dp, StitchTertiary, RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White
                        ) {
                            Text(
                                text = "S/ ${String.format("%.2f", amountToAdd)}",
                                modifier = Modifier.padding(horizontal = 32.dp, vertical = 16.dp),
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Black,
                                color = StitchPrimary
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Surface(
                            modifier = Modifier.size(220.dp),
                            shape = CircleShape,
                            color = StitchPrimaryContainer.copy(alpha = 0.1f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Savings,
                                    contentDescription = null,
                                    tint = StitchPrimary,
                                    modifier = Modifier.size(160.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Tactile Coin Grid
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        CoinButton(label = "10c", onClick = { amountToAdd += 0.10 })
                        CoinButton(label = "20c", onClick = { amountToAdd += 0.20 })
                        CoinButton(label = "50c", onClick = { amountToAdd += 0.50 })
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CoinButton(label = "S/ 1", isGold = true, onClick = { amountToAdd += 1.0 })
                        CoinButton(label = "S/ 2", isBimetallic = true, outerColor = StitchSecondaryContainer, innerColor = StitchTertiaryContainer, onClick = { amountToAdd += 2.0 })
                        CoinButton(label = "S/ 5", isBimetallic = true, outerColor = StitchTertiaryContainer, innerColor = StitchSecondaryContainer, onClick = { amountToAdd += 5.0 })
                    }
                }
            }

            // Bottom Action Button Container
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(32.dp),
                color = StitchSurface.copy(alpha = 0.8f)
            ) {
                Box(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(24.dp)
                ) {
                    Button(
                        onClick = { /* TODO: Save logic */ onBack() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(StitchPrimary, StitchPrimaryDim)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Savings,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                                Text(
                                    text = "¡GUARDAR EN EL CHANCHITO!",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CoinButton(
    label: String,
    isGold: Boolean = false,
    isBimetallic: Boolean = false,
    outerColor: Color = Color.Transparent,
    innerColor: Color = Color.Transparent,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        val size = if (isGold || isBimetallic) 96.dp else 80.dp
        val surfaceColor = when {
            isGold -> StitchTertiaryContainer
            isBimetallic -> outerColor
            else -> StitchSurfaceContainerHighest
        }
        val borderColor = when {
            isGold -> StitchTertiary
            isBimetallic -> if (outerColor == StitchSecondaryContainer) StitchSecondary else StitchTertiary
            else -> StitchOutlineVariant.copy(alpha = 0.3f)
        }

        Surface(
            modifier = Modifier
                .size(size)
                .shadow(4.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.1f)),
            shape = CircleShape,
            color = surfaceColor,
            border = androidx.compose.foundation.BorderStroke(4.dp, borderColor)
        ) {
            Box(contentAlignment = Alignment.Center) {
                // Dotted inner border for small coins
                if (!isGold && !isBimetallic) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(4.dp)
                            .border(2.dp, StitchOnSurfaceVariant.copy(alpha = 0.2f), CircleShape) // Simplified from dotted
                    )
                }
                
                if (isBimetallic) {
                    Surface(
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        color = innerColor,
                        border = androidx.compose.foundation.BorderStroke(2.dp, if (innerColor == StitchTertiaryContainer) StitchTertiary.copy(alpha = 0.4f) else StitchSecondary.copy(alpha = 0.4f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                color = if (innerColor == StitchSecondaryContainer) StitchOnSecondaryContainer else StitchOnTertiaryContainer
                            )
                        }
                    }
                } else {
                    Text(
                        text = label,
                        fontSize = if (isGold) 24.sp else 20.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isGold) StitchOnTertiaryContainer else StitchOnSurfaceVariant
                    )
                }
            }
        }
    }
}
