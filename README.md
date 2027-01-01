# Sistem Informasi Rumah Sakit

Aplikasi desktop untuk administrasi rumah sakit, dibuat dengan Java Swing, NetBeans, dan MySQL. Aplikasi ini mengelola data pasien dan tenaga medis, mencatat transaksi rawat inap dan rawat jalan, serta mencetak laporan.

![Menu utama](docs/menu-utama.png)

## Fitur

- Login admin
- Data utama: pasien, dokter, perawat, obat, ruangan, dan pemeriksaan
- Transaksi rawat inap dan rawat jalan
- Laporan rawat inap dan rawat jalan dengan JasperReports

| Data pasien | Rawat inap |
| --- | --- |
| ![Data pasien](docs/data-pasien.png) | ![Rawat inap](docs/rawat-inap.png) |

| Login | Laporan |
| --- | --- |
| ![Login](docs/login.png) | ![Laporan rawat inap](docs/laporan-rawat-inap.png) |

## Teknologi

- Java 8 dan Swing
- NetBeans (proyek Ant)
- MySQL atau MariaDB
- JasperReports 5.6.0
- JCalendar 1.4

## Cara menjalankan

1. Siapkan JDK 8, NetBeans, dan MySQL (misalnya lewat XAMPP).
2. Buat database bernama `rumah_sakit`, lalu impor `database/rumah_sakit.sql`.
3. Lengkapi file `.jar` sesuai daftar di [`lib/README.md`](lib/README.md).
4. Buka folder ini di NetBeans, lalu jalankan proyeknya (F6).
5. Masuk dengan username `admin` dan password `admin123`.

Koneksi database diatur di `src/login/koneksi.java`. Nilai bawaannya `localhost:3306`, user `root`, tanpa password.

Jalankan aplikasi dari folder proyek, karena file laporan dibaca dari `src/laporan`.

## Jika aplikasi gagal dibuka

| Gejala | Pemeriksaan |
| --- | --- |
| NetBeans menandai referensi rusak | Buka **Project Properties → Libraries**. Cocokkan nama JAR di `lib/` dengan [daftar library](lib/README.md), termasuk akhiran `-bin.jar` pada driver MySQL. |
| Form login tidak muncul saat F6 | Periksa **Project Properties → Run**. Kelas utama proyek adalah `login.Login1`. Gunakan JDK 8 lalu jalankan **Clean and Build**. |
| Login gagal terhubung ke database | Pastikan layanan MySQL berjalan dan skema `rumah_sakit` sudah diimpor. Cocokkan host, port, dan pengguna dengan pengaturan koneksi lokal. |
| Form terbuka tetapi laporan gagal dicetak | Buka proyek dari direktori yang berisi `src/laporan`. Periksa JAR JasperReports, font, dan Groovy di classpath, lalu coba cetak dengan data contoh. |

Konfigurasi bawaan tersedia di [project.properties](nbproject/project.properties). Jangan unggah kredensial lokal atau data pasien asli.

## Struktur

```
database/      skema dan data contoh
docs/          tangkapan layar
lib/           tempat library
src/login/     login, menu utama, koneksi database
src/Master/    tabel data utama
src/jdialog*/  form tambah dan ubah
src/transaksi/ rawat inap dan rawat jalan
src/laporan/   templat JasperReports
src/model/     model tabel
src/javaclass/ kelas entitas
```

## Keterbatasan

- Password admin disimpan sebagai teks biasa.
- Total biaya rawat inap belum dikalikan lama menginap.
- Sebagian query masih menggabungkan teks langsung, belum memakai parameter.

Data di dalam database adalah data contoh, bukan data pasien sungguhan. Aplikasi ini proyek belajar dan belum layak dipakai untuk operasional rumah sakit.

## Pembuat

I Komang Gede Sudana Wijaya
