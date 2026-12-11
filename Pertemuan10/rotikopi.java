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

    // POLYMORPHISM: override tampilkanDeskripsi()
    // dengan versi khusus Roti Kopi
    @Override
    public void tampilkanDeskripsi() {
        System.out.println("Deskripsi Roti Kopi: " + getNama() + " level " + this.levelKopi);
    }
    
}
