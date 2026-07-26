# NavDrawerApp2 - Simulasi Navigation Drawer - Ganti Warna dan tambah screen
## Android Jetpack Compose Project

<img  height="340" alt="Screenshot_20260726_133800_Navigation Drawer App" src="https://github.com/user-attachments/assets/ea8399f6-4252-4f06-894f-1d0307add27c" />
<img  height="340" alt="Screenshot_20260726_133806_Navigation Drawer App" src="https://github.com/user-attachments/assets/f9464d95-5468-43c1-b0d0-069494a39220" /> 


<br> <br>
**Screen**
<br>  <img height="340" alt="Screenshot_20260726_133811_Navigation Drawer App" src="https://github.com/user-attachments/assets/34bc124b-01c7-4e5b-96ec-9da83f17bdb9" />
<img  height="340" alt="Screenshot_20260726_133818_Navigation Drawer App" src="https://github.com/user-attachments/assets/d8d78a04-1a92-44f9-8de9-2eebeec3e728" />
<img  height="340" alt="Screenshot_20260726_133826_Navigation Drawer App" src="https://github.com/user-attachments/assets/114f3a0f-0070-4730-a28e-3cbe9429aae6" />
<img  height="340" alt="Screenshot_20260726_133840_Navigation Drawer App" src="https://github.com/user-attachments/assets/274ca7ef-3a90-42b4-a599-ef4390851f50" />
<img  height="340" alt="Screenshot_20260726_133847_Navigation Drawer App" src="https://github.com/user-attachments/assets/66c1e94b-b6aa-4432-805a-a9419216d3a5" />



---

### Deskripsi
Aplikasi Android yang mendemonstrasikan implementasi **Navigation Drawer** 
menggunakan Jetpack Compose dan Material3.

Terdapat 3 menu di drawer: **Screen 1**, **Screen 2**, dan **Screen 3**.
Setiap screen menampilkan TopAppBar dengan back arrow dan area konten.

---

### Struktur Project

```
NavDrawerApp/
├── app/src/main/
│   ├── java/com/example/navdrawerapp/
│   │   ├── MainActivity.kt                    ← Activity utama (entry point)
│   │   └── ui/
│   │       ├── components/
│   │       │   └── DrawerContent.kt            ← Isi Navigation Drawer (menu)
│   │       ├── navigation/
│   │       │   ├── NavigationRoutes.kt         ← Definisi route setiap halaman
│   │       │   └── NavGraph.kt                 ← Peta navigasi antar halaman
│   │       ├── screens/
│   │       │   ├── HomeScreen.kt               ← Halaman utama + Drawer
│   │       │   ├── ScreenContent.kt            ← Komponen generik screen
│   │       │   ├── Screen1.kt                  ← Halaman Screen 1
│   │       │   ├── Screen2.kt                  ← Halaman Screen 2
│   │       │   └── Screen3.kt                  ← Halaman Screen 3
│   │       └── theme/
│   │           ├── Color.kt                    ← Warna Compose (sinkron color.xml)
│   │           └── Theme.kt                    ← Tema Material3
│   └── res/values/
│       ├── color.xml                           ← Semua warna hexadecimal
│       ├── strings.xml                         ← String resources
│       └── themes.xml                          ← Tema XML
```

---

### Alur Navigasi

```
┌─────────────────────┐
│   HomeScreen        │
│   (Navigation       │──── Geser kiri / tap ikon ≡
│    Drawer)          │
└────────┬────────────┘
         │
    ┌────┼────┐
    ▼    ▼    ▼
Screen1  Screen2  Screen3
    │    │    │
    └────┼────┘
         │ (Back Arrow)
         ▼
    HomeScreen
```

---

### Cara Menjalankan

1. Buka Android Studio
2. Pilih **File → Open** → arahkan ke folder `NavDrawerApp`
3. Tunggu Gradle sync selesai
4. Klik **Run** (▶) atau tekan Shift + F10
5. Pilih emulator atau device fisik

---

### Dependencies Utama

| Library                | Kegunaan                          |
|------------------------|-----------------------------------|
| Jetpack Compose BOM    | UI toolkit modern                 |
| Material3              | Desain komponen Material You      |
| Navigation Compose     | Navigasi antar halaman            |
| Material Icons Extended| Ikon tambahan (Menu, ArrowBack)   |

---

### Warna (color.xml)

Semua warna tersimpan di `res/values/color.xml` dan diduplikasi 
di `Color.kt` untuk penggunaan di Compose.


