package Pertemuan11;

public class pemesananroti {
    private menuroti roti;
    private int jumlah;
    private int bayar;

    private static int totalTransaksi = 0;
    private static int totalPendapatan = 0;

    public void setRoti(menuroti roti) {
        this.roti = roti;
    }
    public void setJumlah(int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah beli harus lebih dari 0");
        }
        this.jumlah = jumlah;
    }

    public void setBayar(int bayar) throws Exception {
        if (bayar < 0) {
            throw new Exception("Uang bayar tidak boleh negatif");
        }
        this.bayar = bayar;
    }

    public menuroti getroti() {
        return this.roti;
    }

    public int getjumlah() {
        return this.jumlah;
    }

    public int getBayar() {
        return this.bayar;
    }

    public int getTotal() {
        return roti.getHarga() * this.jumlah;
    }

    public int getDiskon() {
        if (this.jumlah >= 10) {
            return getTotal() * 10 / 100;
        } else {
            return 0;
        }
    }

    public int getTotalBayar() {
        return getTotal() - getDiskon();
    }

    public int getKembalian() {
        return this.bayar - getTotalBayar();
    }

    public static int getTotalTransaksi() {
        return totalTransaksi;
    }

    public static int getTotalPendapatan() {
        return totalPendapatan;
    }

    public void catatTransaksi() {
        totalTransaksi++;
        totalPendapatan += getTotalBayar();
    }

    public void cetakStruk() {
        System.out.println("==================");
        System.out.println("   Cetak Struk    ");
        System.out.println("==================");
        System.out.println("Nama Roti : " + roti.getNama());
        System.out.println("Harga     : Rp " + roti.getHarga());
        System.out.println("Jumlah    : " + this.jumlah);
        System.out.println("------------------");
        System.out.println("Total     : Rp " + getTotal());
        System.out.println("Diskon    : Rp " + getDiskon());
        System.out.println("Total Setelah Diskon : Rp " + getTotalBayar());
        System.out.println("Bayar     : Rp " + this.bayar);
        System.out.println("Kembali   : Rp " + getKembalian());
        System.out.println("==============================");
        System.out.println(" Terimakasih Sudah Berbelanja ");
        System.out.println("==============================");
    }

    
}
