package com.example.michanchito.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.michanchito.ui.theme.*

data class TransactionUi(
    val id: String,
    val title: String,
    val subtitle: String,
    val amount: Double,
    val isIncome: Boolean,
    val time: String,
    val iconName: String,
    val dateLabel: String = ""
)

@Composable
fun HistoryScreen() {
    val transactions = remember {
        mutableStateListOf(
            TransactionUi("1", "¡Metiste una moneda!", "Ahorro diario", 1.00, true, "10:30 AM", "savings", "Hoy"),
            TransactionUi("2", "Asignado a Helado", "Meta: Verano Feliz", 2.00, false, "9:15 AM", "icecream", "Hoy"),
            TransactionUi("3", "Regalo de Abuelo", "¡Sorpresa especial!", 10.00, true, "5:45 PM", "card_giftcard", "Ayer"),
            TransactionUi("4", "Lavar los platos", "Premio por ayudar", 0.50, true, "2:30 PM", "cleaning_services", "Ayer"),
            TransactionUi("5", "Tarea completada", "Matemáticas", 2.00, true, "11:00 AM", "school", ""),
            TransactionUi("6", "Comprar dulces", "Fiesta de cumpleaños", 1.50, false, "3:00 PM", "cake", "")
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
            HistoryTopAppBar()

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                contentPadding = PaddingValues(top = 24.dp, bottom = 140.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "Mi Historial",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = StitchOnSurface,
                        lineHeight = 42.sp
                    )
                    Text(
                        text = "Mira cómo crece tu tesoro",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = StitchOnSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                var currentDateLabel = ""
                transactions.forEach { transaction ->
                    if (transaction.dateLabel != currentDateLabel && transaction.dateLabel.isNotEmpty()) {
                        item {
                            DateHeader(label = transaction.dateLabel)
                        }
                        currentDateLabel = transaction.dateLabel
                    }
                    item {
                        TransactionCard(transaction)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    SummarySection()
                }
            }
        }

        FloatingActionButton(
            onClick = { },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 120.dp)
                .size(64.dp)
                .shadow(8.dp, CircleShape),
            containerColor = StitchPrimaryContainer,
            contentColor = StitchOnPrimaryContainer,
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Default.AddCircle,
                contentDescription = "Agregar",
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Composable
fun HistoryTopAppBar() {
    Surface(
        color = Color.White.copy(alpha = 0.8f),
        shadowElevation = 8.dp,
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
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = CircleShape,
                    border = androidx.compose.foundation.BorderStroke(2.dp, StitchPrimaryContainer)
                ) {
                    coil.compose.AsyncImage(
                        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuB5HB3NUKwCHkvuvjYomw3zRV8klvuXK18vh_aQXf15NO-TZDeOGOWTSXsRmp3cwEOvLZ4AwPBiAdDAdAxQjiAGmyaROHMWTpsy4ssFNU4Jv3CJr-qXFWULgloKLT0-sxaJh36-eQ9sPDf1CyPqZc4zB9LJyOpsiet8RqdwE9-x_3CL162TaZtW_1TbYudLKZMJYr7xLjYlowSqcGvklDBQWaBbKjaTTi_4AYafVFjHVWbVXBAW5BIGHDH1zA4kSvF9RT3Ht2_8QCs",
                        contentDescription = "Avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                    )
                }
                Text(
                    text = "Piggy Bank",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = StitchPrimary
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Logros",
                    tint = StitchPrimary,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun DateHeader(label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = StitchPrimary,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.width(16.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(StitchSurfaceContainerHigh, RoundedCornerShape(1.dp))
        )
    }
}

@Composable
fun TransactionCard(transaction: TransactionUi) {
    val borderColor = when {
        transaction.isIncome -> StitchSecondaryContainer
        else -> StitchPrimaryContainer
    }

    val amountColor = when {
        transaction.isIncome -> StitchSecondary
        else -> StitchPrimary
    }

    val amountPrefix = if (transaction.isIncome) "+" else "-"

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 0.dp,
                    color = Color.Transparent,
                    shape = RoundedCornerShape(24.dp)
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(8.dp)
                    .fillMaxHeight()
                    .background(borderColor, RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp))
            )

            Surface(
                modifier = Modifier.size(64.dp),
                shape = RoundedCornerShape(16.dp),
                color = borderColor.copy(alpha = 0.2f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = when (transaction.iconName) {
                            "savings" -> "💰"
                            "icecream" -> "🍦"
                            "card_giftcard" -> "🎁"
                            "cleaning_services" -> "🧹"
                            "school" -> "📚"
                            "cake" -> "🎂"
                            else -> "💰"
                        },
                        fontSize = 28.sp
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchOnSurface
                )
                Text(
                    text = transaction.subtitle,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = StitchOnSurfaceVariant
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$amountPrefix S/ ${String.format("%.2f", transaction.amount)}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = amountColor
                )
                Text(
                    text = transaction.time,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = StitchOutlineVariant,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.width(8.dp))
        }
    }
}

@Composable
fun SummarySection() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box {
                Text(
                    text = "📜",
                    fontSize = 64.sp
                )
                Icon(
                    imageVector = Icons.Default.Verified,
                    contentDescription = null,
                    tint = StitchTertiaryContainer,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = 8.dp, y = 8.dp)
                        .size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "¡Sigue así!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = StitchOnSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Has guardado dinero 12 veces este mes. ¡Eres un experto ahorrador!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = StitchOnSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
