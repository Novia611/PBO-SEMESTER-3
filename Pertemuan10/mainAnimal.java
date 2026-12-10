package Pertemuan10;
import java.util.Scanner;

public class mainAnimal {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nama kelinci: ");
        String nama2 = input.next();
        System.out.print("Masukkan umur kelinci: ");
        int umur2 = input.nextInt();

        System.out.print("Masukkan nama sapi: ");
        String nama3 = input.next();
        System.out.print("Masukkan umur sapi: ");
        int umur3 = input.nextInt();

    
        Mamalia h2 = new Kelinci(nama2, umur2);
        Mamalia h3 = new Sapi(nama3, umur3);

        System.out.println();
      
        h2.melahirkan();
        h3.melahirkan();

        System.out.println("Umur kelinci : " + h2.getUmur() + "tahun");
        System.out.println("Umur Sapi : " + h3.getUmur() + "tahun");

         input.close();

    }
}
