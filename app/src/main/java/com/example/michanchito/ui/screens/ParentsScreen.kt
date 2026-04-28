package com.example.michanchito.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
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
fun ParentsScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(StitchSurfaceBright, StitchSurfaceVariant),
                    center = androidx.compose.ui.geometry.Offset.Unspecified
                )
            )
    ) {
        // Floating Decorations (Background)
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 40.dp, y = (-120.dp))
                .size(120.dp)
                .background(StitchTertiary.copy(alpha = 0.1f), CircleShape)
        )
        
        Icon(
            imageVector = Icons.Default.Payments,
            contentDescription = null,
            tint = StitchTertiary.copy(alpha = 0.2f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 40.dp, bottom = 130.dp)
                .size(60.dp)
        )

        Icon(
            imageVector = Icons.Default.Savings,
            contentDescription = null,
            tint = StitchPrimary.copy(alpha = 0.1f),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 40.dp, bottom = 160.dp)
                .size(80.dp)
                .rotate(-12f)
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            ParentsTopAppBar()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(top = 24.dp, bottom = 100.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Header Text
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Para Mamá y Papá",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = StitchOnSurface,
                        textAlign = TextAlign.Center,
                        lineHeight = 36.sp
                    )
                    Text(
                        text = "Escanea este código para ver cuánto está ahorrando Mateo",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = StitchOnSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Main QR Card
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(16.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White
                ) {
                    Box(modifier = Modifier.padding(32.dp)) {
                        // Decorative background blobs
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 40.dp, y = (-40.dp))
                                .size(120.dp)
                                .background(StitchPrimaryContainer.copy(alpha = 0.1f), CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .offset(x = (-40.dp), y = 40.dp)
                                .size(120.dp)
                                .background(StitchTertiaryContainer.copy(alpha = 0.1f), CircleShape)
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(24.dp)
                        ) {
                            // QR Container with Gradient Border
                            Box(
                                modifier = Modifier
                                    .size(220.dp)
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(StitchPrimaryContainer, StitchTertiaryContainer)
                                        ),
                                        RoundedCornerShape(32.dp)
                                    )
                                    .padding(4.dp)
                                    .background(Color.White, RoundedCornerShape(28.dp))
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncImage(
                                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXDqKw8Aayo74KlrhXbnGCXohi-GIg39BNr7n10qxSjdNEBtGosCdljO1KvfOk0ytDMxoYsjPtWFKKw8df46npo0SjFfTPSQmO4vNRf9SQcz7T3UjgjsWvD-iVl57ZqjiFx_q8cbPORKdf3jpc0qkNJowzQj__mFl5VLouH14lK-orHawMjX9kp_SH_gS-SyAl46NDvV-WpVDrILmoWjV8TZxHGllQV26r9fe8GcuFin3OpNk-SZhEmN0B8plX65TV90qQBH3m8sk34",
                                    contentDescription = "QR Code",
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            // ID Text Badge
                            Surface(
                                color = StitchSurfaceContainerLow,
                                shape = CircleShape
                            ) {
                                Text(
                                    text = "ID: MATEO-2024",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = StitchOnSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }
                }

                // Action Button
                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(12.dp, CircleShape),
                    colors = ButtonDefaults.buttonColors(containerColor = StitchPrimary),
                    shape = CircleShape
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "COMPARTIR IMAGEN",
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            fontSize = 14.sp
                        )
                    }
                }

                // Info Note
                Surface(
                    color = StitchTertiaryContainer.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StitchTertiaryContainer.copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(36.dp),
                            shape = CircleShape,
                            color = StitchTertiaryContainer
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = null,
                                    tint = StitchOnTertiaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Text(
                            text = "Tus papás podrán ver tu progreso, pero solo tú puedes mover el dinero de tu alcancía",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = StitchOnTertiaryContainer,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ParentsTopAppBar() {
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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(
                    onClick = { },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Atrás",
                        tint = StitchPrimary
                    )
                }
                Text(
                    text = "Ahorros de Mateo",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchPrimary,
                    letterSpacing = (-0.5).sp
                )
            }

            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                shadowElevation = 4.dp
            ) {
                AsyncImage(
                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBpCc523Fad_wyIRdJpL-FusGoh97X5xt94Rqwz4kGShxoVsSBigatY-soc8gUkgcm4P9rQKuO0BJypcKz0DoNyLA3UlJjovwUYSZ0D6jmb64Ct5W3E8h76VerrlQmLx70rHt-iJECrxaHAOKbO29qqsurPAeLXPcs5jCP4JMSWHEpsIkXgKGcnz_q4onnMFyIp-p53vrTVGFS_iUsBBV3ERNWoGDyZaoeryg62ZilO6CqZ8l4XxmUr3q_MeQTFm4iOZ9syUczhph8",
                    contentDescription = "Avatar",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
