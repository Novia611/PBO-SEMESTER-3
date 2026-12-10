package Pertemuan10;

public class Mamalia {
    protected String nama;
    private int umur;

public Mamalia(String nama, int umur){
    this.nama = nama;
    this.umur = umur;
}
public String getNama(){
    return nama;
}
public int getUmur() {
        return umur;
    }

protected void KelompokHewan(){
    System.out.println(getNama() + " termasuk hewan mamalia, umur " + getUmur() + " tahun");

}
public void melahirkan(){
    System.out.println(getNama() + " termasuk hewan mamalia, umur " + getUmur() + " tahun");
}
    
}

