# Manajemen Data Siswa (Firebase CRUD)

Aplikasi mobile untuk mengelola data siswa secara *real-time* menggunakan **Firebase** dengan alur operasi **Create, Read, Update, dan Delete (CRUD)** yang sederhana dan mudah digunakan.

---

## Fitur Utama

- **Daftar Data Siswa (`Data Firebase`)** — Menampilkan kumpulan data siswa (nama, alamat, dan nomor telepon) dalam bentuk kartu serta tombol tambah (`+`) untuk menambahkan data baru.
- **Tambah Siswa (`Tambah Siswa`)** — Formulir input untuk mengisi **Nama Siswa**, **Alamat Siswa**, dan **Telpon Siswa** lalu menyimpannya ke database.
- **Detail Siswa (`Detail Siswa`)** — Menampilkan informasi lengkap dari siswa yang dipilih, lengkap dengan akses cepat untuk mengubah data (ikon edit) atau menghapus data (`Hapus`).
- **Edit Siswa (`Edit Siswa`)** — Memperbarui informasi data siswa yang sudah tersimpan dan mengirim perubahan melalui tombol `Submit`.
- **Konfirmasi Hapus Data** — Menampilkan dialog konfirmasi (`Perhatian ! / Apakah yakin akan menghapus ini ?`) dengan opsi `Tidak` atau `Ya` sebelum data benar-benar dihapus.

---

## Tangkapan Layar (Screenshots)

| Daftar Data Siswa | Form Tambah Siswa |
| :---: | :---: |
| <img width="260" alt="Daftar Data Siswa" src="https://github.com/user-attachments/assets/1c368ee9-6be5-49b4-9bd5-58d1813eacaf" /> | <img width="260" alt="Form Tambah Siswa" src="https://github.com/user-attachments/assets/95e1c334-e190-493c-805c-ca4a1521dd83" /> |

| Detail Siswa | Edit Siswa |
| :---: | :---: |
| <img width="260" alt="Detail Siswa" src="https://github.com/user-attachments/assets/ec4444f9-7899-4f10-9b3c-68044b35b47e" /> | <img width="260" alt="Edit Siswa" src="https://github.com/user-attachments/assets/08903c54-5b4d-4263-81e7-d382c17f8a6d" /> |

| Konfirmasi Hapus Data | |
| :---: | :---: |
| <img width="260" alt="Konfirmasi Hapus Data" src="https://github.com/user-attachments/assets/bdbf7ab7-4a99-4ab3-b75c-4d6612d9c6e6" /> | |

---

## Teknologi yang Digunakan

- **Bahasa & UI:** Kotlin, Jetpack Compose (Material 3) *(sesuaikan jika menggunakan XML / stack lain)*
- **Backend / Database:** Firebase *(sesuaikan: Realtime Database atau Cloud Firestore)*
- **IDE & Tools:** Android Studio
