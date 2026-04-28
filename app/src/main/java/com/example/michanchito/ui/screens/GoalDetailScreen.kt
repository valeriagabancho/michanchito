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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.foundation.border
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
fun GoalDetailScreen(onBack: () -> Unit, onClaimPrize: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "celebration")
    
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val rotation by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StitchSurface)
    ) {
        // Floating Decorations (Background)
        Icon(
            imageVector = Icons.Default.MonetizationOn,
            contentDescription = null,
            tint = StitchPrimaryContainer.copy(alpha = 0.1f),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 24.dp, top = 100.dp)
                .size(80.dp)
                .rotate(15f)
        )

        Icon(
            imageVector = Icons.Default.BubbleChart,
            contentDescription = null,
            tint = StitchSecondaryContainer.copy(alpha = 0.1f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 180.dp)
                .size(120.dp)
                .rotate(-45f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // TopAppBar
            Surface(
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Atrás",
                            tint = StitchPrimary
                        )
                    }
                    Text(
                        text = "Piggy Bank",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = StitchPrimary
                    )
                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = CircleShape,
                        border = androidx.compose.foundation.BorderStroke(2.dp, StitchPrimaryContainer)
                    ) {
                        AsyncImage(
                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAb1pP_3UddWvFRZXYIH_DVpetdjfUs7A0e-nMwPQreCm8mudOJ3srQFMnpKZN_UgJVVh2pwjJLYEiQWUu2tLBNZw7A3DfEwVPI7MbMPNjAKHBd7UB8CXXXCY3xGyYQV12GFL6SeAjonrA3-XCJ_UpYGDCpEoQRwsBKTh1J9IipdGfptU_OGfGPn-Z1tGS9O_64meuDXdniT2UwXH49h6LPUpcu00ZxXpWG9KnBf8G-rzZql_wrupaNBgNVSFtmrOWRINszBpx8tqU",
                            contentDescription = "Avatar",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(top = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Success Header
                Text(
                    text = "¡Meta Cumplida!",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = StitchPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "¡Lo lograste, Mateo!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = StitchOnSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Hero Card: The Prize
                Box(
                    modifier = Modifier
                        .size(300.dp)
                        .scale(pulseScale),
                    contentAlignment = Alignment.Center
                ) {
                    // Concentric circles
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(StitchTertiaryContainer.copy(alpha = 0.15f), CircleShape)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize(0.85f)
                            .background(StitchTertiaryContainer.copy(alpha = 0.25f), CircleShape)
                    )
                    
                    Surface(
                        modifier = Modifier
                            .fillMaxSize(0.75f)
                            .rotate(rotation)
                            .shadow(24.dp, RoundedCornerShape(24.dp)),
                        shape = RoundedCornerShape(24.dp),
                        color = Color.White
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Surface(
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                color = StitchSecondaryContainer.copy(alpha = 0.2f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(text = "🍦", fontSize = 72.sp)
                                    // Decorative symbols
                                    Icon(
                                        imageVector = Icons.Default.Stars,
                                        contentDescription = null,
                                        tint = StitchTertiaryContainer,
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(8.dp)
                                            .size(24.dp)
                                    )
                                    Icon(
                                        imageVector = Icons.Default.Celebration,
                                        contentDescription = null,
                                        tint = StitchTertiaryContainer,
                                        modifier = Modifier
                                            .align(Alignment.BottomEnd)
                                            .padding(8.dp)
                                            .size(24.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Helado de Chocolate",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = StitchOnSurface
                            )
                            Text(
                                text = "S/15.00",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black,
                                color = StitchPrimary
                            )
                        }
                    }

                    // Proud Piggy Bank with Sunglasses
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = 10.dp, y = 10.dp)
                            .size(100.dp)
                            .shadow(8.dp, CircleShape)
                            .background(StitchPrimaryContainer, CircleShape)
                            .border(4.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Savings,
                            contentDescription = null,
                            tint = StitchPrimary,
                            modifier = Modifier.size(60.dp)
                        )
                        // Sunglasses
                        Row(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .offset(y = (-4).dp)
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(modifier = Modifier.size(24.dp, 16.dp).background(Color(0xFF1A1C1E), CircleShape).border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape))
                            Box(modifier = Modifier.size(24.dp, 16.dp).background(Color(0xFF1A1C1E), CircleShape).border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape))
                        }
                        // COOL Badge
                        Surface(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 4.dp, y = (-4.dp)),
                            color = StitchTertiary,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "COOL",
                                color = StitchOnTertiary,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Black,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                // Progress Feedback
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "PROGRESO TOTAL",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = StitchOnSurfaceVariant,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "100%",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = StitchTertiary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp)
                            .shadow(4.dp, CircleShape),
                        shape = CircleShape,
                        color = StitchSurfaceContainerHigh
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(2.dp)
                                .background(StitchTertiaryContainer, CircleShape)
                        ) {
                            // Shine effect
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(
                                                Color.Transparent,
                                                Color.White.copy(alpha = 0.3f),
                                                Color.Transparent
                                            )
                                        )
                                    )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Ya tienes tus S/15.00 listos para disfrutar tu helado favorito.",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = StitchOnSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Hero CTA: Reclamar Premio
                Button(
                    onClick = onClaimPrize,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp)
                        .shadow(16.dp, RoundedCornerShape(16.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = StitchPrimary),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(StitchPrimaryContainer, StitchPrimary)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CardGiftcard,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                            Text(
                                text = "¡RECLAMAR PREMIO!",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                letterSpacing = 2.sp
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
