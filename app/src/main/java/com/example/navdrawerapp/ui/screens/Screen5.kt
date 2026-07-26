package com.example.navdrawerapp.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.navdrawerapp.ui.theme.NavDrawerAppTheme

/**
 * File Screen5.kt
 */

@Composable
fun Screen5(
    onBackClick: () -> Unit
) {
    ScreenContent(
        title = "Screen 5",
        label = "Selamat Datang di Screen 5",
        description = "Ini adalah halaman terakhir yang ditambahkan untuk melengkapi latihan navigasi drawer kita.",
        onBackClick = onBackClick
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Screen5Preview() {
    NavDrawerAppTheme {
        Screen5(onBackClick = {})
    }
}
