package Pertemuan10;

public class rotikeju extends menuroti{
    private String jenisKeju; 
 
    public rotikeju(String nama, int harga, String jenisKeju) { 
        super(nama, harga); 
        this.jenisKeju = jenisKeju; 
    } 
 
    public String getJenisKeju() { 
        return this.jenisKeju; 
    } 
    public void setJenisKeju(String jenisKeju) { 
        this.jenisKeju = jenisKeju; 
    }

    // BARU: override (polimorfisme)
    @Override
    public String getDeskripsi() {
        return "Roti keju " + this.jenisKeju;
    }

    @Override
    public String infoRasa() {
        return "Rasa gurih dari keju " + this.jenisKeju;
    }

    @Override
    public int hitungDiskon(int jumlah) {
        // diskon 5% jika beli 3 atau lebih
        if (jumlah >= 3) {
            return getHarga() * jumlah * 5 / 100;
        }
        return 0;
    }
    
}
