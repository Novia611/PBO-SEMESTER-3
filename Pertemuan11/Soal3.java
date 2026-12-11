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
