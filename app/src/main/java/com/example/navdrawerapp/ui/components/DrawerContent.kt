package com.example.navdrawerapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navdrawerapp.R
import com.example.navdrawerapp.ui.navigation.Screen
import com.example.navdrawerapp.ui.theme.*

/**
 * File DrawerContent.kt
 * =====================
 * Komponen ini menampilkan isi dari Navigation Drawer.
 *
 * Navigation Drawer = panel samping yang bisa digeser dari kiri.
 * Berisi daftar menu yang bisa diklik untuk berpindah halaman.
 *
 * Analogi: Seperti daftar isi buku. Klik salah satu bab,
 * maka halaman akan langsung berpindah ke bab tersebut.
 */

// Data class untuk menyimpan informasi setiap item menu drawer
data class DrawerMenuItem(
    val screen: Screen,                          // Route tujuan
    val icon: @Composable () -> Unit,            // Ikon menu
    val label: String                            // Teks label menu
)

@Composable
fun DrawerContent(
    currentRoute: String?,                       // Route halaman yang sedang aktif
    onMenuClick: (Screen) -> Unit,               // Callback ketika menu diklik
    modifier: Modifier = Modifier
) {
    // Daftar semua menu yang ditampilkan di drawer
    val menuItems = listOf(
        DrawerMenuItem(
            screen = Screen.Screen1,
            icon = { Icon(Icons.Outlined.Info, contentDescription = "Screen 1") },
            label = "Screen 1"
        ),
        DrawerMenuItem(
            screen = Screen.Screen2,
            icon = { Icon(Icons.Outlined.Person, contentDescription = "Screen 2") },
            label = "Screen 2"
        ),
        DrawerMenuItem(
            screen = Screen.Screen3,
            icon = { Icon(Icons.Outlined.Settings, contentDescription = "Screen 3") },
            label = "Screen 3"
        ),
        DrawerMenuItem(
            screen = Screen.Screen4,
            icon = { Icon(Icons.Outlined.Email, contentDescription = "Screen 4") },
            label = "Screen 4"
        ),
        DrawerMenuItem(
            screen = Screen.Screen5,
            icon = { Icon(Icons.Outlined.Favorite, contentDescription = "Screen 5") },
            label = "Screen 5"
        )
    )

    // Layout utama drawer
    ModalDrawerSheet(
        modifier = modifier,
        drawerContainerColor = BackgroundDrawer      // Warna background drawer (putih)
    ) {
        // === HEADER DRAWER ===
        // Area atas drawer dengan background hijau gelap
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(DrawerHeaderBackground), // Warna hijau gelap dari color.xml
            contentAlignment = Alignment.BottomStart
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                // Latihan 3a: Tambahkan foto/avatar
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(PrimaryLight),
                    tint = DrawerHeaderText
                )
                
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "NavDrawer Green",
                    color = DrawerHeaderText,         // Warna putih dari color.xml
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "latihan@praktek.com",
                    color = DrawerHeaderText.copy(alpha = 0.8f), // Putih semi-transparan
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // === DAFTAR MENU ===
        // Menampilkan setiap menu item menggunakan loop
        menuItems.forEach { menuItem ->
            // Cek apakah menu ini sedang aktif (dipilih)
            val isSelected = currentRoute == menuItem.screen.route

            NavigationDrawerItem(
                icon = menuItem.icon,
                label = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = menuItem.label,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                        
                        // Latihan 3b: Badge atau counter di sebelah kanan label
                        if (isSelected) {
                            Badge(
                                containerColor = Primary,
                                contentColor = TextOnPrimary
                            ) {
                                Text("New")
                            }
                        }
                    }
                },
                selected = isSelected,
                onClick = {
                    // Panggil callback ketika menu diklik
                    onMenuClick(menuItem.screen)
                },
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = DrawerItemSelected,          // Background biru terang saat dipilih
                    selectedTextColor = DrawerItemSelectedText,           // Teks biru saat dipilih
                    selectedIconColor = IconActive,                       // Ikon biru saat dipilih
                    unselectedTextColor = DrawerItemUnselectedText,       // Teks abu-abu saat tidak dipilih
                    unselectedIconColor = IconInactive                    // Ikon abu-abu saat tidak dipilih
                ),
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Garis pembatas (divider) di bawah menu
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = DrawerDivider                     // Warna abu-abu terang dari color.xml
        )
    }
}
