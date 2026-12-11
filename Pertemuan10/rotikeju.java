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

    // POLYMORPHISM: override tampilkanDeskripsi()
    // dengan versi khusus Roti Keju
    @Override
    public void tampilkanDeskripsi() {
        System.out.println("Deskripsi Roti Keju: " + getNama() + " jenis " + this.jenisKeju);
    }
    
}
