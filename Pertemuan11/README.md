**Latihan pertemuan 11**
**Soal 1**

Hasil Outputnya adalah :
A
C
D
E
Huruf B tidak tercetak Karena array angka hanya memiliki 3 data, yaitu pada index 0, 1, dan 2. Ketika program mencoba mengambil data pada index 3, terjadi error karena posisi tersebut tidak tersedia.
Saat error terjadi, program langsung berpindah ke bagian catch, sehingga perintah untuk mencetak huruf B tidak dijalankan.
Setelah itu:
- A dicetak sebelum error terjadi.
- B tidak dicetak karena terjadi error.
- C dicetak oleh bagian catch untuk menangani error.
- D dicetak oleh bagian finally yang selalu dijalankan.
- E dicetak karena program tetap dilanjutkan setelah error berhasil ditangani.
Jadi, output yang di hasilkan di akhir adalah A, C, D, E.

**Soal 2**
Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode

1. int hasil = 15 / 0; → ArithmeticException

Terjadi karena angka 15 dibagi dengan 0. Dalam Java, pembagian dengan nol tidak diperbolehkan, sehingga program menghasilkan error ArithmeticException.

2. String nama = null; System.out.println(nama.length()); → NullPointerException

Terjadi karena variabel nama belum memiliki isi atau nilainya masih null. Namun, program mencoba menghitung panjang teks menggunakan length(). Karena tidak ada teks yang bisa dihitung, maka muncul error NullPointerException.

3. int nilai = Integer.parseInt("sepuluh"); → NumberFormatException

Terjadi karena program mencoba mengubah kata "sepuluh" menjadi angka. Padahal, parseInt() hanya bisa mengubah teks yang berisi angka, seperti "10". Karena itu, muncul error NumberFormatException.

4. int[] data = {1, 2}; System.out.println(data[5]); → ArrayIndexOutOfBoundsException

Terjadi karena array data hanya memiliki 2 isi, yaitu index 0 dan 1. Namun, program mencoba mengambil data pada index 5 yang tidak tersedia. Akibatnya, muncul error ArrayIndexOutOfBoundsException.

**Soal 3**
Mencari dan memperbaiki BUG (DEBUGGING)
JADI PADA SOAL NOMOR 3 INI TERDAPAT 2 kesalahan dalam penggunaan try-catch.
Code sebelum di perbaiki :
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
nah dari code ini  di temukan:
1. Urutan catch terbalik
Penyebab: catch (Exception e) diletakkan sebelum catch (InputMismatchException e).

Hal ini salah karena Exception bisa menangani berbagai jenis error, termasuk InputMismatchException. Akibatnya, catch yang kedua tidak akan bisa dijalankan karena error sudah ditangani oleh catch pertama.

Perbaikan: Letakkan catch (InputMismatchException e) terlebih dahulu, kemudian catch (Exception e) di bawahnya.
2. Input yang salah tidak dibersihkan
Penyebab: Ketika pengguna memasukkan huruf, misalnya abc, program tidak bisa membacanya sebagai angka. Namun, input abc masih tersimpan sehingga terus dibaca kembali oleh program.

Akibatnya, pesan error akan muncul berulang kali dan pengguna tidak bisa memasukkan angka baru.

Perbaikan: Tambahkan sc.nextLine(); di dalam catch untuk membersihkan input yang salah agar pengguna bisa memasukkan data kembali.
Nah setelah itu ada pun code setelah di perbaiki :

package Pertemuan11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {   // spesifik di atas
                System.out.println("Harus berupa angka!");
                sc.nextLine();                      // buang input yang salah
            } catch (Exception e) {                // umum di bawah
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
         sc.close(); 
    }
    
}

Dan hasil Akhir outpunya adalah :
Masukkan umur: empat
Harus berupa angka!
Masukkan umur: 4
Umur: 4

**Soal4**
Menggunakan throw dan throws dalam sebuah method

package Pertemuan11;
public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            tarikSaldo(50000, 0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            tarikSaldo(50000, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}

Dan Hasil Outputnya menunjukan hasil seperti ini :
Error: Saldo tidak mencukupi
Error: Jumlah penarikan harus lebih dari 0
Penarikan berhasil. Sisa saldo: 30000

**Soal 5**
Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:
Tangani jika user memasukkan bukan angka (InputMismatchException).
Tangani jika b bernilai 0 (ArithmeticException).
Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan.

Maka code nya seperti ini:
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine(); // bersihkan input yang salah
            } catch (ArithmeticException e) {
                System.out.println("Pembagi (b) tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
        sc.close();
    }
    
}

Dan hasil output akhirnya seperti ini :
Masukkan bilangan a: dua
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 3
Masukkan bilangan b: 4
Hasil 3 / 4 = 0



