package org.example.utility

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.sp

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Text(
      text = message,
      fontSize = 100.sp,
      lineHeight = 116.sp,
    )
    Text(
      text = from,
      fontSize = 36.sp
    )
}
