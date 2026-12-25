# Kalkula

Kalkulator Android sederhana untuk hitungan sehari-hari. Offline tanpa internet, open source, dan tanpa login.

> **Tentang proyek ini**
> Ini adalah aplikasi pertama yang saya kembangkan, dibuat sebagai bagian dari proses belajar di bootcamp. Tujuannya untuk belajar, jadi untuk perhitungan penting mohon periksa kembali hasilnya.

## Tampilan

| Perkenalan | Ponsel |
|---|---|
| <img src="docs/perkenalan.png" width="240" alt="Perkenalan Kalkula dengan pilihan bahasa"> | <img src="docs/ponsel.png" width="240" alt="Kalkula di ponsel"> |

<img src="docs/tablet.png" width="640" alt="Kalkula di tablet lanskap, layar hitung di kiri dan tombol di kanan">

## Fitur

- Tambah, kurang, kali, bagi, dan sisa bagi (`%`)
- Hasil sementara muncul selagi mengetik
- Perkenalan singkat saat pertama dibuka, dan bisa dibaca lagi dari halaman Tentang
- Tema terang dan gelap mengikuti pengaturan ponsel
- Bahasa Indonesia dan Inggris, bisa dipilih di perkenalan dan halaman Tentang
- Tata letak menyesuaikan ponsel dan tablet, potret maupun lanskap

Tombol `%` menghitung sisa bagi, bukan persen. Contoh: `10 % 3` hasilnya `1`.

## Memasang aplikasi

1. Unduh file APK terbaru dari halaman [Releases](https://github.com/mardiansyahgunting1314/Kalkulator/releases).
2. Buka file itu di ponsel atau tablet Android 7.0 ke atas.
3. Jika diminta, izinkan pemasangan dari sumber tidak dikenal.

Versi baru bisa dipasang langsung di atas v1.0.0.

## Membangun dari kode sumber

Butuh Android Studio dengan Android SDK 33 dan JDK 11 atau 17. Buka folder ini di Android Studio, tunggu sinkronisasi Gradle selesai, lalu tekan **Run**. Aplikasi berjalan di Android 7.0 (API 24) ke atas.

Untuk menjalankan tes:

```bash
sh gradlew testDebugUnitTest
```

## Struktur kode

- `MainActivity.kt`: tombol dan tampilan kalkulator
- `CalculatorEngine.kt`: ketikan dan perhitungan, terpisah dari Android agar mudah dites
- `IntroActivity.kt` dan `AboutActivity.kt`: perkenalan dan halaman Tentang

## Dibuat dengan

Kotlin 1.7.20, Android Gradle Plugin 7.3.1, XML layout dengan View Binding, Material Components, dan [exp4j](https://www.objecthunter.net/exp4j/) untuk menghitung ekspresi.

## Pembuat

Dibuat oleh [Mardiansyah Gunting](https://github.com/mardiansyahgunting1314).

## Lisensi

Open source, lisensi MIT. Lihat [LICENSE](LICENSE).
