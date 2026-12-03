class PersegiPanjang {
    private double panjang;
    private double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }

    // Objek sebagai parameter: luas this dikurangi luas objek lain
    double luasBerwarnaHitam(PersegiPanjang putih) {
        return this.hitungLuas() - putih.hitungLuas();
    }
}

public class Soal5LuasBidang {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);   // bidang besar
        PersegiPanjang dalam = new PersegiPanjang(8, 4);   // bidang putih

        double luasHitam = luar.luasBerwarnaHitam(dalam);
        System.out.println("Luas bidang besar : " + luar.hitungLuas());
        System.out.println("Luas bidang putih : " + dalam.hitungLuas());
        System.out.println("Luas bidang hitam : " + luasHitam);
    }
}
