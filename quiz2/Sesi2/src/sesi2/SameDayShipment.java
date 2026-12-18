public class SameDayShipment extends Shipment implements Trackable {
    public SameDayShipment(String code, int weight) {
        super(code, weight);
    }

    @Override
    public int calculateFee() {
        int fee = weight * 12000;
        return Math.max(fee, 25000);  
    }

    @Override
    public String getTrackingStatus() {
        return code + ": dalam perjalanan (Hari ini)";
    }

    @Override
    public String getInfo() {
        return "[Kargo] " + super.getInfo();
    }
}