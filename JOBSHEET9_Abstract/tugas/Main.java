package tugas;

public class Main {
    public static void main(String[] args) {
        Keledai keledai = new Keledai();
        keledai.displayMakan();
        keledai.tampilkanIdentitas();

        System.out.println();
        Gorilla gorilla = new Gorilla();
        gorilla.displayMakan();
        gorilla.tampilkanIdentitas();

        System.out.println();
        Singa singa = new Singa();
        singa.displayMakan();
        singa.tampilkanIdentitas();
    }
}
