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

    // POLYMORPHISM: override tampilkanDeskripsi()
    // dengan versi khusus Roti Manis
    @Override
    public void tampilkanDeskripsi() {
        System.out.println("Deskripsi Roti Manis: " + getNama() + " isi " + this.isi);
    }
}
