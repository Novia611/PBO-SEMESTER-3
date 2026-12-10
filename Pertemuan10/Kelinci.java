package Pertemuan10;

public class Kelinci extends Mamalia {
    public Kelinci(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void melahirkan() {
        super.KelompokHewan();
        System.out.println(getNama() + " melahirkan banyak anak");
    }
}
