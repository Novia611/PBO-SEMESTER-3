# Pertemuan 1 - Dasar Java

## Materi yang dipelajari
Dasar-dasar Java: tipe data, variabel, ekspresi, dan cara bikin method sederhana.

## Latihan
Di pertemuan ini ada tiga program hitung bangun datar. Semuanya aku kerjakan pakai variabel dan method supaya perhitungannya nggak ditulis berulang di main.

### 1. Luas Segitiga (`LuasSegitiga.java`)
Menghitung luas segitiga dari alas dan tinggi. Alas aku isi 10 dan tinggi 8, hitungnya di method `hitungLuas()` pakai rumus 0.5 x alas x tinggi. Tipe datanya `double`.

```
Alas = 10.0, Tinggi = 8.0
Luas Segitiga = 40.0
```

### 2. Luas Persegi Panjang (`LuasPersegiPanjang.java`)
Menghitung luas persegi panjang dengan panjang 10 dan lebar 5. Method `hitungLuas()` menerima dua parameter lalu mengembalikan hasil kali keduanya. Di sini aku pakai tipe data `int`.

```
panjang = 10,lebar = 5
Luas persegi panjang = 50
```

### 3. Luas dan Keliling Lingkaran (`HitungLingkaran.java`)
Menghitung luas dan keliling lingkaran dengan jari-jari 7. Ada dua method, `hitungLuas()` dan `hitungKeliling()`, dan nilai pi diambil dari `Math.PI`.

```
Jari-jari = 7.0
Luas Lingkaran = 153.93804002589985
Keliling Lingkaran = 43.982297150257104
```

## Cara menjalankan
```
javac NamaFile.java
java NamaFile
```
