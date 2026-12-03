package Pertemuan8;

public class Employe {
    int gajiPokok = 6000000;
}
class Manager extends Employe {
    int tunjanganJabatan = 4000000;
}
class Programmer extends Employe {
    int bonusProject = 2500000;
}
class Kasir extends Employe {
    int uangMakan = 800000;
}

class main {
    public static void main(String[]args) {
        Manager P1 = new Manager();
        System.out.println("Manager di perusahaan");
        System.out.println("Gaji pokok : " + P1.gajiPokok + "Tunjangan jabatan : "+ P1.tunjanganJabatan);

        System.out.println();

        Programmer P2 = new Programmer();
        System.out.println("Programmer di Perusahaan");
        System.out.println("Gaji Pokok : " + P2.gajiPokok + "Bonus Project : " + P2.bonusProject);

        System.out.println();

        Kasir P3 = new Kasir();
        System.out.println("Kasir di Perusahaan");
        System.out.println("Gaji Pokok : " + P3.gajiPokok + "Uang Makan : " + P3.uangMakan);
    }
}
