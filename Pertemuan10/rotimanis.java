package Pertemuan10;

public class rotimanis extends menuroti{
    private String isi; 
public rotimanis(String nama, int harga, String isi) { 
super(nama, harga);    
this.isi = isi; 
} 
public String getIsi() { 
return this.isi; 
} 
public void setIsi(String isi) { 
this.isi = isi; 
}

// BARU: override (polimorfisme)
@Override
public String getDeskripsi() {
    return "Roti manis isi " + this.isi;
}

@Override
public String infoRasa() {
    return "Rasa manis dengan isi " + this.isi;
}

@Override
public int hitungDiskon(int jumlah) {
    // diskon 10% jika beli 5 atau lebih
    if (jumlah >= 5) {
        return getHarga() * jumlah * 10 / 100;
    }
    return 0;
    
}
}
