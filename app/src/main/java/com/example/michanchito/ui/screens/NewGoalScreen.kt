package com.example.michanchito.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michanchito.ui.theme.*

data class IconOption(
    val name: String,
    val emoji: String,
    val iconName: String
)

@Composable
fun NewGoalScreen(onBack: () -> Unit, onGoalCreated: (String, Double, String) -> Unit = { _, _, _ -> }) {
    var selectedIcon by remember { mutableStateOf<IconOption?>(null) }
    var goalName by remember { mutableStateOf("") }
    var targetAmount by remember { mutableDoubleStateOf(50.0) }

    val icons = listOf(
        IconOption("Helado", "🍦", "icecream"),
        IconOption("Fútbol", "⚽", "sports_soccer"),
        IconOption("Videojuegos", "🎮", "sports_esports"),
        IconOption("Libro", "📚", "menu_book"),
        IconOption("Juguetes", "🧸", "toys"),
        IconOption("Bicicleta", "🚲", "pedal")
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StitchSurface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopAppBarNewGoal(onBack = onBack)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(top = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡Elige un premio!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchOnSurface
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    icons.take(3).forEach { iconOption ->
                        IconSelectorItem(
                            iconOption = iconOption,
                            isSelected = selectedIcon == iconOption,
                            onClick = { selectedIcon = iconOption }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    icons.drop(3).forEach { iconOption ->
                        IconSelectorItem(
                            iconOption = iconOption,
                            isSelected = selectedIcon == iconOption,
                            onClick = { selectedIcon = iconOption }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                OutlinedTextField(
                    value = goalName,
                    onValueChange = { goalName = it },
                    placeholder = {
                        Text(
                            text = "¿Qué quieres comprar?",
                            color = StitchOnSurfaceVariant.copy(alpha = 0.6f)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(32.dp)),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = StitchPrimaryContainer,
                        unfocusedBorderColor = Color.Transparent,
                        focusedContainerColor = StitchSurfaceContainerHighest,
                        unfocusedContainerColor = StitchSurfaceContainerHighest
                    ),
                    shape = RoundedCornerShape(32.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "¿Cuánto necesitas?",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchOnSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp),
                    color = StitchSurfaceContainerHighest
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                if (targetAmount > 5.0) {
                                    targetAmount -= 5.0
                                }
                            },
                            modifier = Modifier
                                .size(56.dp)
                                .background(StitchSecondaryContainer, CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "Reducir",
                                tint = StitchOnSecondaryContainer,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "S/ ${String.format("%.2f", targetAmount)}",
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Black,
                                color = StitchOnSurface
                            )
                            Text(
                                text = "SOLES PERUANOS",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = StitchSecondary,
                                letterSpacing = 2.sp
                            )
                        }

                        IconButton(
                            onClick = {
                                targetAmount += 5.0
                            },
                            modifier = Modifier
                                .size(56.dp)
                                .background(StitchSecondaryContainer, CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Aumentar",
                                tint = StitchOnSecondaryContainer,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        if (goalName.isNotBlank() && selectedIcon != null) {
                            onGoalCreated(goalName, targetAmount, selectedIcon!!.emoji)
                            onBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(16.dp),
                    enabled = goalName.isNotBlank() && selectedIcon != null
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(StitchPrimary, StitchPrimaryDim)
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "¡LISTO! 🚀",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            letterSpacing = 2.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-32).dp, y = 80.dp)
                .size(128.dp)
                .background(StitchPrimaryContainer.copy(alpha = 0.2f), CircleShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-32).dp, y = 300.dp)
                .size(160.dp)
                .background(StitchSecondaryContainer.copy(alpha = 0.2f), CircleShape)
        )
    }
}

@Composable
fun IconSelectorItem(
    iconOption: IconOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Surface(
            modifier = Modifier
                .size(80.dp)
                .shadow(if (isSelected) 8.dp else 0.dp, CircleShape),
            shape = CircleShape,
            color = if (isSelected) StitchSurfaceContainerLowest else StitchSurfaceContainerLow,
            border = androidx.compose.foundation.BorderStroke(
                width = if (isSelected) 4.dp else 0.dp,
                color = if (isSelected) StitchPrimaryContainer else Color.Transparent
            )
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = iconOption.emoji,
                    fontSize = 36.sp
                )
            }
        }
    }
}

@Composable
fun TopAppBarNewGoal(onBack: () -> Unit) {
    Surface(
        color = Color.Transparent,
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
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.clickable { onBack() }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver",
                    tint = StitchPrimary,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "Nueva Meta",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchPrimary
                )
            }
            Spacer(modifier = Modifier.width(40.dp))
        }
    }
}
