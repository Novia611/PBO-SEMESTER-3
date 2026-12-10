package Pertemuan10;

public class Sapi extends Mamalia {
    public Sapi(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void melahirkan() {
        super.KelompokHewan();
        System.out.println(getNama() + " melahirkan satu anak");
    }
}
