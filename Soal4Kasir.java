import java.util.Scanner;

class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon; // dalam persen

    // Hanya harga barang
    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    // Harga barang dan jumlah barang
    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    // Data lengkap
    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        return subtotal - (subtotal * diskon / 100);
    }

    void tampil() {
        System.out.println("Harga barang  : " + hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total harga   : " + hitungTotal());
        System.out.println();
    }
}

public class Soal4Kasir {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Harga barang  : ");
        double harga = in.nextDouble();
        System.out.print("Jumlah barang : ");
        int jumlah = in.nextInt();
        System.out.print("Diskon (%)    : ");
        double diskon = in.nextDouble();
        System.out.println();

        System.out.println("--- Hanya harga barang ---");
        new Kasir(harga).tampil();

        System.out.println("--- Harga dan jumlah barang ---");
        new Kasir(harga, jumlah).tampil();

        System.out.println("--- Data lengkap ---");
        new Kasir(harga, jumlah, diskon).tampil();
    }
}
