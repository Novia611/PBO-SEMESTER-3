package Pertemuan2;
import java.util.Scanner;

public class LivecodeJAJARGENJANG {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int alas, tinggi, rumus;

        System.out.println("=== Luas Jajar Genjang ===");
        System.out.print("masukan alas");
        alas = input.nextInt();
        System.out.print("masukan tinggi");
        tinggi = input.nextInt();

        rumus = alas * tinggi;

        System.out.println("rumus jajar genjang " + rumus);
    }
    
}
