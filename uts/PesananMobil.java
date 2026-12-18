
public class PesananMobil extends Pesanan {
    private int kursi;

    public PesananMobil(String id, String namaPenumpang, double jarakKm, int kursi) {
        super(id, namaPenumpang, jarakKm);
        this.kursi = kursi;
    }

    @Override
    public int hitungTarif() {
        return super.hitungTarif() + 3000;
    }

    @Override
    public String info() {
        return super.info() + " [Mobil, " + kursi + " kursi]";
    }
}

