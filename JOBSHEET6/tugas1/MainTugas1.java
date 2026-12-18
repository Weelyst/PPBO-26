package id.ac.polinema.inheritance.tugas1;

public class MainTugas1 {
    public static void main(String[] args) {
        DaftarGaji daftar = new DaftarGaji(10);
        daftar.addPegawai(new Pegawai("P001", "Budi", "Malang"));
        daftar.addPegawai(new Dosen("D001", "Siti", "Surabaya", 12));
        daftar.printSemuaGaji();
    }
}
