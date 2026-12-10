public class LuasPersegiPanjang {
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args){
        int panjang = 10;
        int lebar = 5;

        int luas = hitungLuas(panjang, lebar);
        System.out.println("panjang = " + panjang + ",lebar = " + lebar);
        System.out.println("Luas persegi panjang = " + luas);
    }
}
