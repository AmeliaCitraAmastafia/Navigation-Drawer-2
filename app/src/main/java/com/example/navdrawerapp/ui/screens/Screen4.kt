package com.example.navdrawerapp.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.navdrawerapp.ui.theme.NavDrawerAppTheme

/**
 * File Screen4.kt
 */

@Composable
fun Screen4(
    onBackClick: () -> Unit
) {
    ScreenContent(
        title = "Screen 4",
        label = "Selamat Datang di Screen 4",
        description = "Ini adalah halaman tambahan keempat yang berhasil ditambahkan ke sistem navigasi drawer.",
        onBackClick = onBackClick
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Screen4Preview() {
    NavDrawerAppTheme {
        Screen4(onBackClick = {})
    }
}
