package com.example.michanchito

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.michanchito.ui.theme.MiChanchitoTheme
import com.example.michanchito.ui.theme.PrimaryYellow
import com.example.michanchito.ui.theme.AccentBlue

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.michanchito.navigation.Screen
import com.example.michanchito.ui.screens.*
import com.example.michanchito.ui.components.GoalItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiChanchitoTheme {
                val navController = rememberNavController()
                
                NavHost(
                    navController = navController,
                    startDestination = Screen.Splash.route
                ) {
                    composable(Screen.Splash.route) {
                        SplashScreen(onTimeout = {
                            navController.navigate(Screen.Onboarding.route) {
                                popUpTo(Screen.Splash.route) { inclusive = true }
                            }
                        })
                    }
                    composable(Screen.Onboarding.route) {
                        OnboardingScreen(onFinish = {
                            navController.navigate(Screen.Dashboard.route) {
                                popUpTo(Screen.Onboarding.route) { inclusive = true }
                            }
                        })
                    }
                    composable(Screen.Dashboard.route) {
                        DashboardContainer(
                            onAddMoney = {
                                navController.navigate(Screen.AddMoney.route)
                            },
                            onNewGoal = {
                                navController.navigate(Screen.NewGoal.route)
                            },
                            onGoalClick = {
                                navController.navigate(Screen.GoalDetail.route)
                            }
                        )
                    }
                    composable(Screen.AddMoney.route) {
                        AddMoneyScreen(onBack = {
                            navController.popBackStack()
                        })
                    }
                    composable(Screen.NewGoal.route) {
                        NewGoalScreen(onBack = {
                            navController.popBackStack()
                        })
                    }
                    composable(Screen.GoalDetail.route) {
                        GoalDetailScreen(
                            onBack = {
                                navController.popBackStack()
                            },
                            onClaimPrize = {
                                navController.navigate(Screen.Success.route)
                            }
                        )
                    }
                    composable(Screen.Success.route) {
                        SuccessScreen(onBackToHome = {
                            navController.navigate(Screen.Dashboard.route) {
                                popUpTo(Screen.Dashboard.route) { inclusive = true }
                            }
                        })
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardContent() {
    var totalBalance by remember { mutableStateOf(150.0) }
    var showAddDialog by remember { mutableStateOf(false) }
    var amountToAdd by remember { mutableStateOf("") }

    val goals = remember {
        mutableStateListOf(
            com.example.michanchito.model.SavingGoal("1", "Nuevo Juguete", 500.0, 150.0, "🧸"),
            com.example.michanchito.model.SavingGoal("2", "Helado", 50.0, 50.0, "🍦"),
            com.example.michanchito.model.SavingGoal("3", "Bicicleta", 2000.0, 300.0, "🚲")
        )
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("¡Añadir monedas! 🪙") },
            text = {
                OutlinedTextField(
                    value = amountToAdd,
                    onValueChange = { amountToAdd = it },
                    label = { Text("¿Cuántas monedas?") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val amount = amountToAdd.toDoubleOrNull() ?: 0.0
                        totalBalance += amount
                        showAddDialog = false
                        amountToAdd = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryYellow, contentColor = Color(0xFF5D4037))
                ) {
                    Text("Ahorrar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "¡Hola, Ahorrador!",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFF5D4037),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Card del Saldo (El Chanchito)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = PrimaryYellow)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "🐷 Mi Chanchito",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF5D4037)
                        )
                        Text(
                            text = "$${String.format("%.2f", totalBalance)}",
                            fontSize = 56.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF5D4037)
                        )
                        Surface(
                            color = Color.White.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "¡Vas muy bien! 🚀",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF5D4037)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Mis Metas",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5D4037)
                )
                TextButton(onClick = { /* Ver todas */ }) {
                    Text("Ver todas", color = AccentBlue)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(goals) { goal ->
                    GoalItem(goal)
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = PrimaryYellow,
            contentColor = Color(0xFF5D4037)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Añadir monedas")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    MiChanchitoTheme {
        DashboardContent()
    }
}