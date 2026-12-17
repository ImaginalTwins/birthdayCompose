package org.example.utility

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.text.style.*

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
  Column (
    verticalArrangement = Arrangement.Center,
    modifier = modifier.padding(8.dp),
  )
  {
    Text(
      text = message,
      fontSize = 100.sp,
      lineHeight = 116.sp,
      textAlign = TextAlign.Center
    )
    Text(
      text = from,
      fontSize = 36.sp,
      modifier = Modifier
        .padding(16.dp)
        .align(alignment = Alignment.End)
    )
  }
}
