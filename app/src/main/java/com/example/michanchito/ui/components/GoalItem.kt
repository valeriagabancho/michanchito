package com.example.michanchito.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun GoalItem(goal: SavingGoal) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(16.dp),
                color = StitchSecondaryContainer.copy(alpha = 0.2f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = goal.icon, fontSize = 32.sp)
                }
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = goal.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = StitchOnSurface
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                val progress = (goal.currentAmount / goal.targetAmount).toFloat()
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp),
                    color = StitchSecondary,
                    trackColor = StitchSecondary.copy(alpha = 0.1f),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = "S/ ${goal.currentAmount} de S/ ${goal.targetAmount} (${(progress * 100).toInt()}%)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = StitchOnSurfaceVariant
                )
            }
            
            if (goal.currentAmount >= goal.targetAmount) {
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "🎉", fontSize = 24.sp)
            }
        }
    }
}
