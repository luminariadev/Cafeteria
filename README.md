# ☕ Cafeteria
### Aplikasi Pemesanan Menu Makanan dan Minuman Sederhana

[![Android CI](https://github.com/luminariadev/cafeteria/actions/workflows/ci.yml/badge.svg)](https://github.com/luminariadev/cafeteria/actions/workflows/ci.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-SDK_35-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)


Cafeteria adalah aplikasi Android sederhana berbasis **Kotlin** yang menampilkan daftar menu makanan dan minuman menggunakan **RecyclerView**.
Pengguna dapat memilih beberapa menu sekaligus, melihat pesanan, dan mengisi data alamat pengiriman.
Aplikasi ini juga memiliki tampilan **Splash Screen**, **Login**, **Register**, dan **Profile** dengan navigasi melalui **Bottom Navigation Bar**.

---

## 📱 Tampilan Aplikasi

| Halaman | Preview |
|----------|----------|
| Home | ![Home Screen](screenshots/home.png) |
| Login | ![Login Screen](screenshots/login.png) |
| Order | ![Order Screen](screenshots/order.png) |
| Address Form | ![Alamat Pengiriman](screenshots/address.png) |

---

## 🧭 Struktur Activity

| Activity | Fungsi |
|-----------|--------|
| `SplashActivity` | Tampilan awal aplikasi sebelum masuk ke halaman utama |
| `AuthChoiceActivity`, `SignInActivity`, `SignUpActivity` | Halaman autentikasi pengguna (hanya tampilan) |
| `MainActivity` | Halaman utama dengan daftar menu dan navigasi bawah |
| `OrderDetailActivity` | Menampilkan detail pesanan pengguna |
| `AddressFormActivity` | Form untuk mengisi nama, alamat, dan kontak penerima |
| `ThankYouActivity` | Halaman ucapan terima kasih setelah order dikirim |

---

## 🧩 Fitur Utama

- Menampilkan daftar menu makanan/minuman menggunakan **RecyclerView**
- Menambahkan beberapa item menu sekaligus ke daftar pesanan
- Menampilkan detail dan form alamat pengguna
- Navigasi antar halaman dengan **Bottom Navigation Bar**
- Tampilan responsif menggunakan **ConstraintLayout dan LinearLayout**
- Splash screen dan tampilan login/register sederhana

---

## 📂 Cuplikan Kode Penting

**AndroidManifest.xml**
```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    package="lat.pam.myrecyclerviewdicoding">

    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.MyRecyclerViewDicoding">

        <activity android:name=".ThankYouActivity" />
        <activity android:name=".AddressFormActivity" />
        <activity android:name=".OrderDetailActivity" />
        <activity android:name=".MainActivity" />
        <activity android:name=".AuthChoiceActivity" />
        <activity android:name=".SignInActivity" />
        <activity android:name=".SignUpActivity" />

        <activity
            android:name=".SplashActivity"
            android:exported="true"
            android:theme="@style/Theme.MyRecyclerViewDicoding.NoActionBar">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

---

## ⚙️ Teknologi yang Digunakan

- **Android Studio (Kotlin)**
- **RecyclerView**
- **LinearLayout & ConstraintLayout**
- **BottomNavigationView**
- **Intent (Explicit & Implicit)**

---

## 📘 Cara Menjalankan Project

1. Clone repositori:
   ```bash
   git clone https://github.com/username/Cafeteria.git
   ```
2. Buka di Android Studio.
3. Jalankan emulator (Pixel 3a atau setara).
4. Klik **Run ▶️**.

---

## 📋 Catatan

Aplikasi ini belum menggunakan database atau backend, seluruh navigasi dilakukan melalui **Intent antar activity**.
Cocok sebagai latihan untuk memahami konsep **Interaksi Manusia dan Komputer (IMK)**, terutama desain antarmuka pengguna dan alur navigasi.

---

## 👩‍💻 Pengembang

**Rizkia Nuari**  
Program Studi Informatika  
Mata Kuliah: *Interaksi Manusia dan Komputer*
