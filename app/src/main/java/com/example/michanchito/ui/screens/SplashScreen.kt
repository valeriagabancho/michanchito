package com.example.michanchito.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michanchito.ui.theme.SplashGradientEnd
import com.example.michanchito.ui.theme.SplashGradientStart
import com.example.michanchito.ui.theme.StitchPrimary
import kotlinx.coroutines.delay
import androidx.compose.animation.core.EaseInOut

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "piggy_float")
    val floatAnim by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )

    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SplashGradientStart, SplashGradientEnd)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Abstract Background Shapes
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = (-40).dp, y = (-40).dp)
                .size(256.dp)
                .blur(80.dp)
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f), CircleShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 20.dp, y = 20.dp)
                .size(288.dp)
                .blur(80.dp)
                .background(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.3f), CircleShape)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 32.dp)
        ) {
            // Piggy SVG Implementation using Canvas
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .offset(y = floatAnim.dp),
                contentAlignment = Alignment.Center
            ) {
                // Shadow
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = 16.dp)
                        .width(160.dp)
                        .height(20.dp)
                        .blur(20.dp)
                        .background(Color.Black.copy(alpha = 0.05f), CircleShape)
                )

                PiggyIllustration(modifier = Modifier.fillMaxSize())
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Branding Text
            Surface(
                color = StitchPrimary.copy(alpha = 0.4f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.shadow(2.dp, RoundedCornerShape(12.dp))
            ) {
                Text(
                    text = "Mi Chanchito Ahorrador",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                )
            }

            Text(
                text = "¡TU FUTURO COMIENZA AQUÍ!",
                color = StitchPrimary.copy(alpha = 0.8f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        // Loading Indicator
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LoaderDots()
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "CARGANDO AHORROS...",
                color = StitchPrimary.copy(alpha = 0.6f),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.sp
            )
        }

        // Decorative Icons
        Icon(
            imageVector = Icons.Default.MonetizationOn,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 120.dp, end = 40.dp)
                .size(40.dp)
        )
        Icon(
            imageVector = Icons.Default.Savings,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 120.dp, start = 40.dp)
                .size(48.dp)
        )
    }
}

@Composable
fun PiggyIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val pinkBody = Color(0xFFFFB6C1)
        val darkPink = Color(0xFFFF8DA1)
        val nosePink = Color(0xFFD6335C)

        // Ears
        val leftEar = Path().apply {
            moveTo(w * 0.275f, h * 0.35f)
            quadraticTo(w * 0.225f, h * 0.2f, w * 0.375f, h * 0.275f)
            close()
        }
        drawPath(leftEar, darkPink)

        val rightEar = Path().apply {
            moveTo(w * 0.725f, h * 0.35f)
            quadraticTo(w * 0.775f, h * 0.2f, w * 0.625f, h * 0.275f)
            close()
        }
        drawPath(rightEar, darkPink)

        // Feet
        drawRoundRect(
            color = darkPink,
            topLeft = Offset(w * 0.325f, h * 0.775f),
            size = Size(w * 0.1f, h * 0.125f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx())
        )
        drawRoundRect(
            color = darkPink,
            topLeft = Offset(w * 0.575f, h * 0.775f),
            size = Size(w * 0.1f, h * 0.125f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx())
        )

        // Body
        drawOval(
            color = pinkBody,
            topLeft = Offset(w * 0.125f, h * 0.25f),
            size = Size(w * 0.75f, h * 0.6f)
        )

        // Head Overlay
        drawCircle(
            color = pinkBody,
            center = Offset(w * 0.5f, h * 0.525f),
            radius = w * 0.275f
        )

        // Tail
        val tailPath = Path().apply {
            moveTo(w * 0.875f, h * 0.55f)
            quadraticTo(w * 0.95f, h * 0.5f, w * 0.9f, h * 0.45f)
        }
        drawPath(tailPath, darkPink, style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round))

        // Snout
        drawOval(
            color = darkPink,
            topLeft = Offset(w * 0.39f, h * 0.575f),
            size = Size(w * 0.22f, h * 0.16f)
        )
        drawCircle(color = nosePink, center = Offset(w * 0.46f, h * 0.575f + h * 0.08f), radius = 3.5.dp.toPx())
        drawCircle(color = nosePink, center = Offset(w * 0.54f, h * 0.575f + h * 0.08f), radius = 3.5.dp.toPx())

        // Eyes
        drawCircle(color = Color(0xFF2D2D2D), center = Offset(w * 0.39f, h * 0.475f), radius = 6.dp.toPx())
        drawCircle(color = Color(0xFF2D2D2D), center = Offset(w * 0.61f, h * 0.475f), radius = 6.dp.toPx())

        // Eye Sparkles
        drawCircle(color = Color.White, center = Offset(w * 0.40f, h * 0.465f), radius = 2.dp.toPx())
        drawCircle(color = Color.White, center = Offset(w * 0.62f, h * 0.465f), radius = 2.dp.toPx())

        // Coin Slot
        drawRoundRect(
            color = nosePink,
            topLeft = Offset(w * 0.425f, h * 0.275f),
            size = Size(w * 0.15f, h * 0.03f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(3.dp.toPx()),
            alpha = 0.3f
        )
    }
}

@Composable
fun LoaderDots() {
    val infiniteTransition = rememberInfiniteTransition(label = "loader")
    val dotCount = 3
    val dotColors = listOf(
        MaterialTheme.colorScheme.primaryContainer,
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.tertiaryContainer
    )

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(dotCount) { index ->
            val delay = index * 120
            val height by infiniteTransition.animateFloat(
                initialValue = 16f,
                targetValue = 32f,
                animationSpec = infiniteRepeatable(
                    animation = tween(600, delayMillis = delay, easing = EaseInOut),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "dot_$index"
            )
            val topPadding by infiniteTransition.animateFloat(
                initialValue = 16f,
                targetValue = 0f,
                animationSpec = infiniteRepeatable(
                    animation = tween(600, delayMillis = delay, easing = EaseInOut),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "dot_pad_$index"
            )

            Box(
                modifier = Modifier
                    .padding(top = topPadding.dp)
                    .width(12.dp)
                    .height(height.dp)
                    .clip(CircleShape)
                    .background(dotColors[index % dotColors.size])
            )
        }
    }
}
