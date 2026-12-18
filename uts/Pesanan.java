
public class Pesanan {
    private String id;
    private String namaPenumpang;
    private double jarakKm;
    private Driver driver;

    public Pesanan (String id, String namaPenumpang, double jarakKm){
        this.id = id;
        this.namaPenumpang = namaPenumpang;
        this.jarakKm = jarakKm;
        this.driver = null;
    }
    public void tugaskan (Driver driver){
        this.driver = driver;
    }
   public int hitungTarif() {
        if (driver == null) {
            return 0;
        }
        return (int) Math.round(jarakKm * driver.getTarifPerKm());
    }

    public int hitungTotal(Promo promo) {
        int tarif = hitungTarif();
        if (promo != null) {
            int diskon = (tarif * promo.getPersen()) / 100;
            return tarif - diskon;
        }
        return tarif;
    }

    public String info() {
        return id + " - " + namaPenumpang + " (" + jarakKm + " km)";
    }
}
    

