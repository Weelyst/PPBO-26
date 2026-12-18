

public class PesananMotor extends Pesanan {
    public PesananMotor(String id, String namaPenumpang, double jarakKm) {
        super(id, namaPenumpang, jarakKm);
    }
    @Override
    public int hitungTarif() {
        int tarifDasar = super.hitungTarif();
        return Math.max(tarifDasar, 8000);
    }

    @Override
    public String info() {
        return super.info() + " [Motor]";
    }
}

