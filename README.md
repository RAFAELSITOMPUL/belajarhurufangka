# 🧸 Belajar Huruf & Angka

Aplikasi edukasi interaktif Android yang dirancang khusus untuk anak-anak usia dini (balita/PAUD) untuk membantu mereka mengenal huruf, angka, serta melatih daya ingat melalui permainan yang menyenangkan.

## ✨ Fitur Utama

*   **🅰️ Pengenalan Huruf A–Z**: Daftar huruf lengkap dengan visual yang ceria.
*   **🔢 Pengenalan Angka**: Membantu anak mengenal angka dasar.
*   **🗣️ Suara Otomatis (TTS)**: Menggunakan teknologi *Text-To-Speech* untuk mengucapkan setiap huruf dan angka saat diklik.
*   **🎮 Game Cocokkan**: Permainan interaktif untuk mencocokkan huruf yang melatih kemampuan kognitif anak.
*   **⭐ Sistem Reward**: Anak mendapatkan bintang setiap kali berhasil menjawab pertanyaan dalam game.
*   **🎨 UI Ramah Anak**: Desain berwarna-warni dengan tombol berukuran besar dan navigasi yang sangat mudah.

## 🛠️ Teknologi yang Digunakan

*   **Bahasa**: Java
*   **IDE**: Android Studio
*   **UI Components**:
    *   `ConstraintLayout` & `LinearLayout`
    *   `RecyclerView` dengan `GridLayoutManager`
    *   `Material Design 3`
    *   `BottomNavigationView` untuk navigasi yang mudah dijangkau.
*   **API/Utility**:
    *   `Android Text-To-Speech (TTS)` untuk audio otomatis.
    *   `SharedPreferences` untuk menyimpan progres bintang (Reward).
    *   `Vector Drawables` untuk ikon yang tajam.

## 📂 Struktur Proyek

```text
├── ui/                 # Activity untuk setiap halaman (Huruf, Angka, Game, Reward)
├── adapter/            # Adapter untuk RecyclerView (Huruf & Angka)
├── model/              # Model data untuk Huruf dan Angka
├── util/               # Helper untuk Suara (TTS) dan Manajemen Reward
└── res/                # Aset visual (layout, drawable, menu, values)
```

## 🚀 Cara Menjalankan

1.  Clone repository ini atau download file ZIP.
2.  Buka project menggunakan **Android Studio**.
3.  Tunggu proses **Gradle Sync** selesai.
4.  Hubungkan perangkat Android atau gunakan Emulator.
5.  Klik **Run 'app'**.

---
Dibuat dengan ❤️ untuk membantu pendidikan anak-anak Indonesia.
