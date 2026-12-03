class Barisan {
    // Array dikirim sebagai referensi, sehingga isinya berubah di pemanggil
    void isiBarisan(int[] arr, int awal) {
        arr[0] = awal;
        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] * 2;
        }
    }

    void tampilkan(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
}

public class Soal7PassByReference {
    public static void main(String[] args) {
        int[] angka = new int[5];
        Barisan b = new Barisan();

        b.isiBarisan(angka, 6);   // angka terisi lewat referensi
        b.tampilkan(angka);       // {6, 12, 24, 48, 96}
    }
}
