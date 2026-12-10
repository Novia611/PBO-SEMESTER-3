package Pertemuan10;

public class memorymanagement {
   public static String tampilkanHasil(menuroti roti1, menuroti roti2,
            menuroti roti3) {

        int jumlahMenu = menuroti.getJumlahMenu();

        menuroti salinan = roti1;
        boolean samaObjek = (roti1 == salinan);

        int hash1 = System.identityHashCode(roti1);
        int hash2 = System.identityHashCode(roti2);
        int hash3 = System.identityHashCode(roti3);

        Runtime rt = Runtime.getRuntime();
        long sebelum = (rt.totalMemory() - rt.freeMemory()) / 1024;

        int[] dataSementara = new int[100000];
        dataSementara[0] = 1;
        long saatDipakai = (rt.totalMemory() - rt.freeMemory()) / 1024;

        dataSementara = null; 
        System.gc();         
        long sesudah = (rt.totalMemory() - rt.freeMemory()) / 1024;

        
        return "Menu: " + jumlahMenu
                + ", sama objek: " + samaObjek
                + ", hash: " + hash1 + "/" + hash2 + "/" + hash3
                + ", memori (KB): " + sebelum + "/" + saatDipakai + "/" + sesudah;
    }
    
}
