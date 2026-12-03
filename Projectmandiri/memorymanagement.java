package Projectmandiri;

public class memorymanagement {
    public static void demoCallingSequence(MenuRoti roti) {
        System.out.println("Starting demoCallingSequence");
        System.out.println("demoCallingSequence calling prosesPesanan");
        prosesPesanan(roti);
        System.out.println("demoCallingSequence calling infoStatic");
        infoStatic();
        System.out.println("Leaving demoCallingSequence");
    }
 
    public static void prosesPesanan(MenuRoti roti) {
        System.out.println("Starting prosesPesanan");
        System.out.println("prosesPesanan calling hitungTotalSederhana");
        int total = hitungTotalSederhana(roti.getHarga(), 12);
        System.out.println("Total 12 " + roti.getNama() + " = Rp " + total);
        System.out.println("Leaving prosesPesanan");
    }
 
    public static void infoStatic() {
        System.out.println("Starting infoStatic");
        System.out.println("Jumlah objek menuroti di heap : " + MenuRoti.getJumlahMenu());
        System.out.println("Leaving infoStatic");
    }
 
    public static int hitungTotalSederhana(int harga, int jumlah) {
        int temp;
        temp = harga * jumlah;
        return temp;
    }
 
    public static void demoSimpleVariables() {
        int x = 5000;
        int y;
        y = hitungTotalSederhana(x, 3);
        System.out.println("Harga " + x + " x 3 = " + y);
    }
 
    public static void tampilkanSemua(MenuRoti r1, MenuRoti r2, MenuRoti r3) {
        System.out.println(r1.getNama() + " - Rp " + r1.getHarga());
        System.out.println(r2.getNama() + " - Rp " + r2.getHarga());
        System.out.println(r3.getNama() + " - Rp " + r3.getHarga());
    }
 
    public static void demoReferenceVariables() {
        MenuRoti a, b, c;
        a = new MenuRoti("Roti Tawar", 6000);
        b = new MenuRoti("Roti Manis", 4500);
        c = a;
        tampilkanSemua(a, b, c);
 
        c.setHarga(7000);
        System.out.println("Harga a setelah c diubah : Rp " + a.getHarga());
 
        a = null;
        b = null;
        c = null;
        System.gc();
    }
 
    public static void jalankanDemo(MenuRoti roti1, MenuRoti roti2,MenuRoti roti3) {
        System.out.println();
        System.out.println("===== A. Typical Calling Sequence =====");
        demoCallingSequence(roti1);
 
        System.out.println();
        System.out.println("===== B. Call Frames - Simple Variables =====");
        demoSimpleVariables();
 
        System.out.println();
        System.out.println("===== C. Call Frames - Reference Variables =====");
        tampilkanSemua(roti1, roti2, roti3);
        demoReferenceVariables();
    }
    
    
}
