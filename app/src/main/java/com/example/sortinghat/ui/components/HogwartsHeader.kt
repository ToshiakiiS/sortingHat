package com.example.sortinghat.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.sortinghat.R

@Composable
fun HogwartsHeader() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HogwartsLogo()
        Text(
            text = "É O CHAPÉU SELETOR",
            fontSize = 18.sp,
            color = Color.White,
            fontFamily = FontFamily(Font(R.font.cinzel_decorative_bold))
        )
    }
}

@Preview
@Composable
private fun HogwartsHeaderPreview() {
    HogwartsHeader()
}