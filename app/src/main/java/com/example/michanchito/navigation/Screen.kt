package com.example.michanchito.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Dashboard : Screen("dashboard")
    
    // Bottom Nav Screens within Dashboard
    object Home : Screen("home")
    object Goals : Screen("goals")
    object History : Screen("history")
    object Parents : Screen("parents")
    object AddMoney : Screen("add_money")
    object NewGoal : Screen("new_goal")
    object GoalDetail : Screen("goal_detail")
    object Success : Screen("success")
}
