# Pertemuan 3

Di pertemuan ini aku belajar pakai percabangan (`if`, `else if`, `else`) dan `switch`. Semua program meminta input dari keyboard lewat `Scanner`, lalu hasilnya ditampilkan sesuai kondisi yang dipilih.

## Isi Folder

### 1. Diskon.java
Program untuk menghitung diskon belanja. Kita mengisi jumlah pembelian, lalu program menentukan diskonnya:
- Belanja Rp 1.000.000 ke atas: diskon 20%
- Belanja Rp 500.000 ke atas: diskon 15%
- Belanja Rp 100.000 ke atas: diskon 10%
- Di bawah Rp 100.000: tidak ada diskon

Setelah itu program menampilkan persen diskon, jumlah potongan, dan total yang harus dibayar.

### 2. Namahari.java
Program untuk menampilkan nama hari dari angka yang kita masukkan. Angka 0 sampai 6 mewakili Minggu sampai Sabtu (0 = Minggu, 1 = Senin, dan seterusnya). Kalau angkanya di luar 0-6, program akan bilang kodenya tidak valid. Program ini memakai `switch case`.

### 3. bilanganbesar.java
Program untuk mencari bilangan yang paling besar dari dua bilangan. Kita isi dua angka, lalu program membandingkannya. Kalau kedua angka sama, program akan memberi tahu bahwa keduanya sama besar.

### 4. ganjilgenap.java
Program untuk mengecek sebuah bilangan itu ganjil atau genap. Caranya dengan membagi angka dengan 2 dan melihat sisanya (`%`). Kalau sisanya 0 berarti genap, kalau tidak berarti ganjil.

## Yang Dipelajari
- Mengambil input dengan `Scanner`
- Percabangan `if`, `else if`, dan `else`
- `switch case` untuk pilihan yang jumlahnya tetap
- Operator perbandingan (`>`, `>=`, `==`) dan operator sisa bagi (`%`)
