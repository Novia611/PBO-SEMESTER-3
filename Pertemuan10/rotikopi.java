package Pertemuan10;

public class rotikopi extends menuroti {
     private String levelKopi; 
 
    public rotikopi(String nama, int harga, String levelKopi) { 
        super(nama, harga); 
        this.levelKopi = levelKopi; 
    } 
 
    public String getLevelKopi() { 
        return this.levelKopi; 
    } 
    public void setLevelKopi(String levelKopi) { 
        this.levelKopi = levelKopi; 
    } 

    // BARU: override (polimorfisme)
    @Override
    public String getDeskripsi() {
        return "Roti kopi level " + this.levelKopi;
    }

    @Override
    public String infoRasa() {
        return "Rasa kopi level " + this.levelKopi;
    }

    @Override
    public int hitungDiskon(int jumlah) {
        // diskon tetap Rp 1000 jika beli 4 atau lebih
        if (jumlah >= 4) {
            return 1000;
        }
        return 0;
    }
    
}
