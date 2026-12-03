package Pertemuan6;

public class pemesananroti {
    private menuroti roti;
    private int jumlah;
    private int bayar;

    // setter method untuk roti
    public void setRoti(menuroti roti) {
        this.roti = roti;
    }

    // setter method untuk jumlah (validasi: harus > 0)
    public void setJumlah(int jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        } else {
            this.jumlah = 0;
        }
    }

    // setter method untuk uang bayar (tidak boleh negatif)
    public void setBayar(int bayar) {
        if (bayar >= 0) {
            this.bayar = bayar;
        } else {
            this.bayar = 0;
        }
    }

    // getter method
    public menuroti getRoti() {
        return this.roti;
    }

    public int getJumlah() {
        return this.jumlah;
    }

    public int getBayar() {
        return this.bayar;
    }

    // getter method untuk total (harga x jumlah)
    public int getTotal() {
        return roti.getHarga() * this.jumlah;
    }

    // getter method untuk diskon 10% jika beli >= 10
    public int getDiskon() {
        if (this.jumlah >= 10) {
            return getTotal() * 10 / 100;
        } else {
            return 0;
        }
    }

    // getter method untuk total setelah diskon
    public int getTotalBayar() {
        return getTotal() - getDiskon();
    }

    // getter method untuk kembalian
    public int getKembalian() {
        return this.bayar - getTotalBayar();
    }

    // method untuk mencetak struk
    public void cetakStruk() {
        System.out.println("=================");
        System.out.println("   Cetak Struk   ");
        System.out.println("=================");
        System.out.println("Nama Roti : " + roti.getNama());
        System.out.println("Harga     : Rp " + roti.getHarga());
        System.out.println("Jumlah    : " + this.jumlah);
        System.out.println("-----------------");
        System.out.println("Total     : Rp " + getTotal());
        System.out.println("Diskon    : Rp " + getDiskon());
        System.out.println("Total Setelah Diskon : Rp " + getTotalBayar());
        System.out.println("Bayar     : Rp " + this.bayar);
        System.out.println("Kembali   : Rp " + getKembalian());
        System.out.println("=============================");
        System.out.println(" Terimakasih Sudah Berbelanja ");
        System.out.println("=============================");
    }

}