import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BangunDatar bangunDatar = new BangunDatar();

        System.out.println("Masukkan Panjang:");
        double panjang = input.nextDouble();

        System.out.println("Masukkan Lebar:");
        double lebar = input.nextDouble();

        double luasPersegiPanjang = bangunDatar.luasPersegiPanjang(panjang, lebar);
        System.out.println("Luas Persegi panjang adalah " + luasPersegiPanjang);

        System.out.println();

        System.out.println("Masukkan Panjang:");
        double alas = input.nextDouble();

        System.out.println("Masukkan Tinggi:");
        double tinggi = input.nextDouble();

        double luasSegitiga = bangunDatar.luasSegitiga(alas, tinggi);
        System.out.println("Luas Segitiga siku siku adalah " + luasSegitiga);

        System.out.println();

        System.out.println("Masukkan Jari-jari Lingkaran:");
        double jariJari = input.nextDouble();

        double luasLingkaran = bangunDatar.luasLingkaran(jariJari);
        System.out.println("Luas Lingkaran adalah " + luasLingkaran);

        input.close();
    }
}