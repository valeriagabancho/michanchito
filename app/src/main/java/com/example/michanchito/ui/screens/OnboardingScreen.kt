package com.example.michanchito.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face3
import androidx.compose.material.icons.filled.Face4
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michanchito.ui.theme.*

import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var selectedAge by remember { mutableStateOf(4) }
    var selectedAvatar by remember { mutableStateOf("Chanchito") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Decorative Organic Background Blobs
        Box(
            modifier = Modifier
                .offset(x = (-80).dp, y = (-80).dp)
                .size(384.dp)
                .blur(60.dp)
                .background(
                    Brush.linearGradient(listOf(Color(0xFFFF85A1), Color(0xFFFFB7C5))),
                    CircleShape,
                    alpha = 0.15f
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 80.dp)
                .size(500.dp)
                .blur(80.dp)
                .background(
                    Brush.linearGradient(listOf(Color(0xFF9AE1FF), Color(0xFFC4EEFF))),
                    CircleShape,
                    alpha = 0.2f
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 48.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom = 40.dp)) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .shadow(2.dp, RoundedCornerShape(16.dp))
                        .padding(bottom = 24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Savings,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(16.dp)
                            .size(48.dp)
                    )
                }
                Text(
                    text = "¡Hola!",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "¿Cómo te llamas?",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Form Section
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(40.dp)) {
                // Name Input
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("Escribe tu nombre aquí...", color = MaterialTheme.colorScheme.outlineVariant) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(999.dp)),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        trailingIcon = {
                            Surface(
                                color = Color.White,
                                shape = CircleShape,
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(36.dp)
                                    .shadow(2.dp, CircleShape)
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(8.dp))
                            }
                        }
                    )
                }

                // Age Selection
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "¿CUÁNTOS AÑOS TIENES?",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        letterSpacing = 2.sp,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AgeButton(3, selectedAge == 3, MaterialTheme.colorScheme.secondaryContainer) { selectedAge = 3 }
                        AgeButton(4, selectedAge == 4, MaterialTheme.colorScheme.primaryContainer) { selectedAge = 4 }
                        AgeButton(5, selectedAge == 5, MaterialTheme.colorScheme.tertiaryContainer) { selectedAge = 5 }
                        AgeButton(6, selectedAge == 6, Color(0xFF8CD3F0), label = "6+") { selectedAge = 6 }
                    }
                }

                // Avatar Selection
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "ELIGE TU PERSONAJE",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        letterSpacing = 2.sp,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        AvatarButton("Niño", Icons.Default.Face3, StitchSecondaryContainer, selectedAvatar == "Niño") { selectedAvatar = "Niño" }
                        AvatarButton("Chanchito", Icons.Default.Savings, StitchPrimaryContainer, selectedAvatar == "Chanchito", isLarge = true) { selectedAvatar = "Chanchito" }
                        AvatarButton("Niña", Icons.Default.Face4, StitchTertiaryContainer, selectedAvatar == "Niña") { selectedAvatar = "Niña" }
                    }
                }
            }

            // Footer Action
            Column(modifier = Modifier.padding(top = 24.dp)) {
                Button(
                    onClick = onFinish,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = Color(0xFF6A0F2E)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StitchPrimary
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = "¡EMPEZAR!",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(Icons.Default.RocketLaunch, contentDescription = null, modifier = Modifier.size(32.dp))
                    }
                }
                Text(
                    text = "Al continuar aceptas nuestra Política de Privacidad Divertida",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.outline,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                )
            }
        }
    }
}

@Composable
fun RowScope.AgeButton(age: Int, isSelected: Boolean, color: Color, label: String = age.toString(), onClick: () -> Unit) {
    val scale = if (isSelected) 1.1f else 1.0f
    val shadow = if (isSelected) 4.dp else 0.dp
    
    Surface(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .aspectRatio(1f)
            .scale(scale)
            .shadow(shadow, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) Color.White else MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(if (isSelected) 0.dp else 1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.1f))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.drawBehind {
                val strokeWidth = 4.dp.toPx()
                drawLine(
                    color = color,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = strokeWidth
                )
            }
        ) {
            Text(
                text = label,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = if (isSelected) StitchPrimary else color
            )
            Text(
                text = "AÑOS",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant
            )
        }
    }
}

@Composable
fun AvatarButton(name: String, icon: ImageVector, color: Color, isSelected: Boolean, isLarge: Boolean = false, onClick: () -> Unit) {
    val size = if (isLarge) 112.dp else 80.dp
    val iconSize = if (isLarge) 60.dp else 40.dp
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(color.copy(alpha = if (isSelected) 0.4f else 0.3f))
                .then(
                    if (isSelected) Modifier.border(4.dp, if (isLarge) StitchPrimary else color, CircleShape)
                    else Modifier
                )
                .padding(if (isLarge) 4.dp else 0.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isLarge) StitchPrimary else color,
                modifier = Modifier.size(iconSize)
            )
        }
        Spacer(modifier = Modifier.height(if (isLarge) 16.dp else 12.dp))
        Text(
            text = name,
            fontSize = if (isLarge) 16.sp else 14.sp,
            fontWeight = if (isLarge) FontWeight.ExtraBold else FontWeight.Bold,
            color = if (isSelected) (if (isLarge) StitchPrimary else color) else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
