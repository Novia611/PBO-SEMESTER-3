package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Sistemroti {
    static Scanner input = new Scanner(System.in);

    public static int bacaAngka(String pesan) throws Exception {
        try {
            System.out.print(pesan);
            int angka = input.nextInt();
            input.nextLine(); // buang sisa enter di buffer
            return angka;
        } catch (InputMismatchException e) {
            input.nextLine(); // WAJIB: buang input salah dari buffer supaya tidak infinite loop
            throw new Exception("Input harus berupa bilangan bulat");
        } catch (Exception e) {
            throw e;
        }
    }

    public static void main(String[] args) {

        menuroti roti1 = new rotimanis("Roti Coklat", 5000, "Coklat");
        menuroti roti2 = new rotikeju("Roti Coklat Keju", 4000, "Cheddar");
        menuroti roti3 = new rotikopi("Roti Kopi", 3000, "Normal");

        String ulang = "y";

        try {
            while (ulang.equalsIgnoreCase("y")) {

                pemesananroti pesan = new pemesananroti();

                System.out.println("================");
                System.out.println("    Toko Roti   ");
                System.out.println("================");
                System.out.println("No.   NAMA ROTI   HARGA");

                // Pemanggilan Polimorfisme
                System.out.println("1. " + roti1.getNama() + " Rp " + roti1.getHarga());
                roti1.tampilkanDeskripsi();

                System.out.println("2. " + roti2.getNama() + " Rp " + roti2.getHarga());
                roti2.tampilkanDeskripsi();

                System.out.println("3. " + roti3.getNama() + " Rp " + roti3.getHarga());
                roti3.tampilkanDeskripsi();

                while (true) {
                    try {
                        int pilihan = bacaAngka("Pilih Roti (1-3) : ");

                        if (pilihan == 1) {
                            pesan.setRoti(roti1);
                        } else if (pilihan == 2) {
                            pesan.setRoti(roti2);
                        } else if (pilihan == 3) {
                            pesan.setRoti(roti3);
                        } else {
                            throw new Exception("Pilihan Roti Tidak Tersedia");
                        }
                        break;
                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                        System.out.println();
                    }
                }

                while (true) {
                    try {
                        pesan.setJumlah(bacaAngka("Jumlah Beli : "));
                        break;
                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                        System.out.println();
                    }
                }

                System.out.println("Total harga : Rp " + pesan.getTotal());
                System.out.println("Diskon : Rp " + pesan.getDiskon());
                System.out.println("Total Setelah Diskon : Rp " + pesan.getTotalBayar());

                while (true) {
                    try {
                        pesan.setBayar(bacaAngka("Uang bayar : Rp "));
                        break;
                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                        System.out.println();
                    }
                }

                if (pesan.getBayar() < pesan.getTotalBayar()) {
                    System.out.println("Uang kurang Rp " + (pesan.getTotalBayar() - pesan.getBayar()) + ", Transaksi Dibatalkan");
                } else {
                    pesan.cetakStruk();
                    pesan.catatTransaksi();
                }

                System.out.print("Beli lagi ? (y/n) : ");
                ulang = input.nextLine();

                System.out.println();
            }
        } finally {
            input.close();
            System.out.println("Scanner ditutup (blok finally dijalankan)");
        }

        System.out.println("Pesanan Selesai");

        System.out.println();
        System.out.println("Jumlah menu roti     : " + menuroti.getJumlahMenu());
        System.out.println("Total transaksi      : " + pemesananroti.getTotalTransaksi());
        System.out.println("Total pendapatan     : Rp " + pemesananroti.getTotalPendapatan());
    }
    
}
