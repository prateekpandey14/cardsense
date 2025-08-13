package com.example.creditcardtracker.ui.common

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.creditcardtracker.ui.dashboard.PieChartData

val pieChartColors = listOf(
    Color(0xFFF44336), Color(0xFFE91E63), Color(0xFF9C27B0), Color(0xFF673AB7),
    Color(0xFF3F51B5), Color(0xFF2196F3), Color(0xFF03A9F4), Color(0xFF00BCD4),
    Color(0xFF009688), Color(0xFF4CAF50), Color(0xFF8BC34A), Color(0xFFCDDC39)
)

@Composable
fun PieChart(
    data: List<PieChartData>,
    modifier: Modifier = Modifier
) {
    val totalAmount = data.sumOf { it.amount }

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(200.dp)) {
                var startAngle = -90f
                data.forEachIndexed { index, item ->
                    val sweepAngle = (item.amount / totalAmount * 360).toFloat()
                    drawArc(
                        color = pieChartColors[index % pieChartColors.size],
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = true
                    )
                    startAngle += sweepAngle
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Legend(data = data)
    }
}

@Composable
private fun Legend(data: List<PieChartData>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        data.forEachIndexed { index, item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(pieChartColors[index % pieChartColors.size])
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "${item.categoryName}: $${"%.2f".format(item.amount)}")
            }
        }
    }
}
