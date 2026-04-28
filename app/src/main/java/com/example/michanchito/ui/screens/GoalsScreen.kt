package com.example.michanchito.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michanchito.model.SavingGoal
import com.example.michanchito.ui.theme.*

@Composable
fun GoalsScreen(onNewGoalClick: () -> Unit = {}, onGoalClick: () -> Unit = {}) {
    val goals = remember {
        mutableStateListOf(
            SavingGoal("1", "Helado de Chocolate", 15.0, 10.0, "🍦"),
            SavingGoal("2", "Pelota de Fútbol", 60.0, 25.0, "⚽"),
            SavingGoal("3", "Videojuego Nuevo", 120.0, 5.0, "🎮")
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StitchSurface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopAppBarSection()
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "Tus Metas",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = StitchOnSurface,
                    lineHeight = 38.sp
                )
                Text(
                    text = "¡Sigue ahorrando para tus premios!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = StitchOnSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
                
                Spacer(modifier = Modifier.height(24.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = 120.dp)
                ) {
                    items(goals) { goal ->
                        GoalCard(goal, onClick = onGoalClick)
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onNewGoalClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 120.dp)
                .size(56.dp)
                .shadow(8.dp, CircleShape),
            containerColor = StitchPrimary,
            contentColor = Color.White,
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Nueva Meta",
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun TopAppBarSection() {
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
                    color = Color(0xFFBBDEFB),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                    shadowElevation = 4.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Face,
                            contentDescription = null,
                            tint = Color(0xFF1976D2),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                Text(
                    text = "¡Hola, Mateo!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
            
            Text(
                text = "Piggy",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
        }
    }
}

@Composable
fun GoalCard(goal: SavingGoal, onClick: () -> Unit) {
    val progress = (goal.currentAmount / goal.targetAmount).coerceIn(0.0, 1.0)
    val progressPercent = (progress * 100).toInt()
    
    val emoji = goal.icon

    val containerColor = when {
        progress >= 0.66 -> StitchPrimaryContainer
        progress >= 0.30 -> StitchSecondaryContainer
        else -> StitchSurfaceContainerHighest
    }
    
    val statusText = when {
        progress >= 0.66 -> "¡Casi llegas!"
        progress >= 0.30 -> "A paso firme"
        else -> "Falta un poco más"
    }
    
    val statusColor = when {
        progress >= 0.66 -> StitchPrimary
        progress >= 0.30 -> StitchSecondary
        else -> StitchOnSurfaceVariant
    }
    
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Surface(
                    modifier = Modifier.size(64.dp),
                    shape = CircleShape,
                    color = containerColor
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = emoji,
                            fontSize = 32.sp
                        )
                    }
                }
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = goal.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = StitchOnSurface
                    )
                    Text(
                        text = statusText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = statusColor
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "S/ ${String.format("%.2f", goal.currentAmount)} de S/ ${String.format("%.2f", goal.targetAmount)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = StitchOnSurfaceVariant
                    )
                    Text(
                        text = "$progressPercent%",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = statusColor
                    )
                }
                
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(16.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = StitchSurfaceContainerHighest
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress.toFloat()),
                        shape = RoundedCornerShape(8.dp),
                        color = StitchTertiaryContainer
                    ) {}
                }
            }
        }
    }
}
