package Pertemuan4;

import java.util.Scanner;

public class Progresproject {
    static Scanner input = new Scanner(System.in);

    static String nama1 = "Roti Coklat";
    static int harga1 = 5000;

    static String nama2 = "Roti Keju";
    static int harga2 = 6000;

    static String nama3 = "Roti Pandan";
    static int harga3 = 4000;

    public static void tampilkanDaftar() {

        System.out.println("=================================");
        System.out.println("            TOKO ROTI");
        System.out.println("=================================");
        System.out.println("No  Nama Roti          Harga");
        System.out.println("1.  " + nama1 + "       Rp" + harga1);
        System.out.println("2.  " + nama2 + "         Rp" + harga2);
        System.out.println("3.  " + nama3 + "       Rp" + harga3);
        System.out.println("=================================");
    }

    public static void cetakStruk(String nama, int harga, int jumlah, int total, int bayar, int kembalian) {

        System.out.println("\n=================================");
        System.out.println("          STRUK PEMBELIAN");
        System.out.println("=================================");
        System.out.println("Nama Roti : " + nama);
        System.out.println("Harga     : Rp" + harga);
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("---------------------------------");
        System.out.println("Total     : Rp" + total);
        System.out.println("Bayar     : Rp" + bayar);
        System.out.println("Kembalian : Rp" + kembalian);
        System.out.println("=================================");
        System.out.println("   Terima kasih sudah berbelanja");
        System.out.println("=================================");
    }
    public static void main(String[] args) {

        String ulang = "y";

        while (ulang.equalsIgnoreCase("y")) {

            tampilkanDaftar();

            System.out.print("Pilih roti (1-3) : ");
            int pilihan = input.nextInt();

            String nama = "";
            int harga = 0;

            if (pilihan == 1) {

                nama = nama1;
                harga = harga1;

            } else if (pilihan == 2) {

                nama = nama2;
                harga = harga2;

            } else if (pilihan == 3) {

                nama = nama3;
                harga = harga3;

            } else {

                System.out.println("Pilihan roti tidak tersedia.");
                input.nextLine();
                continue;
            }

            System.out.print("Jumlah beli       : ");
            int jumlah = input.nextInt();

            int total = harga * jumlah;

            System.out.println("Total harga       : Rp" + total);

            System.out.print("Uang bayar        : Rp");
            int bayar = input.nextInt();
            input.nextLine();

            if (bayar < total) {

                System.out.println("Uang kurang Rp" + (total - bayar) + ". Transaksi dibatalkan.");

            } else {

                int kembalian = bayar - total;

                cetakStruk(nama, harga, jumlah, total, bayar, kembalian);
            }

            System.out.print("\nBeli lagi? (y/n) : ");
            ulang = input.nextLine();
        }

        System.out.println("Program selesai.");
        input.close();
    }
}
