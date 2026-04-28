package com.example.michanchito.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.michanchito.ui.theme.*

@Composable
fun SuccessScreen(onBackToHome: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "celebration")
    
    val piggyScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "piggyScale"
    )

    val starAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "starAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color.White, StitchSurface)
                )
            )
    ) {
        // Background Decorative Elements
        Box(modifier = Modifier.fillMaxSize().padding(32.dp)) {
            Box(modifier = Modifier.size(64.dp).offset(x = 40.dp, y = 80.dp).background(StitchSecondaryContainer.copy(alpha = 0.3f), CircleShape).blur(20.dp))
            Box(modifier = Modifier.size(96.dp).align(Alignment.TopEnd).offset(x = (-20).dp, y = 140.dp).background(StitchTertiaryContainer.copy(alpha = 0.3f), CircleShape).blur(30.dp))
            Box(modifier = Modifier.size(128.dp).align(Alignment.BottomStart).offset(x = 20.dp, y = (-240).dp).background(StitchPrimaryContainer.copy(alpha = 0.2f), CircleShape).blur(40.dp))
            
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = StitchTertiary.copy(alpha = starAlpha),
                modifier = Modifier.offset(x = 60.dp, y = 40.dp).size(40.dp).rotate(12f)
            )
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = StitchSecondary.copy(alpha = starAlpha),
                modifier = Modifier.align(Alignment.TopEnd).offset(x = (-80).dp, y = 120.dp).size(32.dp).rotate(-12f)
            )
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = StitchPrimary.copy(alpha = starAlpha),
                modifier = Modifier.align(Alignment.BottomEnd).offset(x = (-40).dp, y = (-320).dp).size(48.dp).rotate(45f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Header Identity
            Text(
                text = "¡Felicidades!",
                fontSize = 52.sp,
                fontWeight = FontWeight.Black,
                color = StitchPrimary,
                textAlign = TextAlign.Center,
                letterSpacing = (-2).sp
            )
            Box(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .width(96.dp)
                    .height(8.dp)
                    .background(StitchTertiaryContainer, CircleShape)
            )

            Spacer(modifier = Modifier.height(64.dp))

            // Hero Celebration Character
            Box(
                modifier = Modifier.size(300.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.BrightnessHigh,
                    contentDescription = null,
                    tint = StitchTertiaryContainer.copy(alpha = 0.4f),
                    modifier = Modifier.size(240.dp).scale(1.5f)
                )
                
                AsyncImage(
                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBPos6-0Q7gDMiTXZlcF91ymD6A7wlya4Zkl8S1YUoyuGUgewW2-D3dLFinIZQD5fc4IgoR3XKD42d-fZJA5KV7sjgK7gr78AFlCILOLeJuirNSiJuAOym3krr-aO77SX3xCqtsqYtMvvrxxK0ZCuNAobKHT880MrlYnG1gpDJiNBQ0Ngc-FPnK4ktoex_VdNP2l5gxFYf81XPiNezn17Xm0R2e5bRrdMY_2wRAqACllePK3yR6dI6hGsr78oBZn0_81RE6Flk8lds",
                    contentDescription = "Happy Piggy",
                    modifier = Modifier
                        .size(280.dp)
                        .scale(piggyScale),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Goal Achievement Message
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(16.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                color = Color.White.copy(alpha = 0.8f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 40.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "¡Lo lograste!",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = StitchOnSurface,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                    Text(
                        text = "¡Disfruta tu premio!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = StitchOnSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    Row(
                        modifier = Modifier.padding(top = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        AchievementBadge(
                            icon = Icons.Default.Savings,
                            text = "META CUMPLIDA",
                            color = StitchSecondary
                        )
                        AchievementBadge(
                            icon = Icons.Default.Redeem,
                            text = "RECOMPENSA",
                            color = StitchTertiary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Action Button
            Button(
                onClick = onBackToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(24.dp, RoundedCornerShape(16.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = StitchPrimary),
                shape = RoundedCornerShape(16.dp),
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
                            imageVector = Icons.Default.Home,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = "VOLVER AL INICIO",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 2.sp
                        )
                    }
                }
            }
        }

        // Foreground Sparks
        Icon(
            imageVector = Icons.Default.Celebration,
            contentDescription = null,
            tint = StitchPrimaryContainer.copy(alpha = starAlpha),
            modifier = Modifier.align(Alignment.BottomStart).padding(24.dp).size(40.dp)
        )
        Icon(
            imageVector = Icons.Default.EmojiEvents,
            contentDescription = null,
            tint = StitchSecondaryContainer.copy(alpha = starAlpha),
            modifier = Modifier.align(Alignment.BottomEnd).padding(24.dp).size(40.dp)
        )
    }
}

@Composable
fun AchievementBadge(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.15f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = text,
                color = color,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
