public class MainOverload {

    public static void main(String[] args) {
        System.out.println("Main utama dijalankan");

        main(10);
        main("Belajar Java");
        main(10, 20);
    }

    public static void main(int angka) {
        System.out.println("Main dengan parameter int: " + angka);
    }

    public static void main(String teks) {
        System.out.println("Main dengan parameter String: " + teks);
    }

    public static void main(int a, int b) {
        System.out.println("Main dengan dua parameter int: " + (a + b));
    }
}