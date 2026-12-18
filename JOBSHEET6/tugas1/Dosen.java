package id.ac.polinema.inheritance.tugas1;

public class Dosen extends Pegawai {
    protected static final int TARIF_SKS = 100000;
    protected int jumlahSKS;

    public Dosen(String nip, String nama, String alamat, int jumlahSKS) {
        super(nip, nama, alamat);
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double getGaji() {
        return super.getGaji() + jumlahSKS * TARIF_SKS;
    }
}
