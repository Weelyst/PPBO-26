
public abstract class Shipment {
    protected String code;
    protected int weight;
    protected String TrackingStatus;
    protected int InsuranceFee;

    public Shipment(String code, int weight) {
        this.code = code;
        this.weight = weight;
        this.TrackingStatus = TrackingStatus;
    }

    public String getCode() {
        return code;
    }

    public int getWeight() {
        return weight;
    }
    public int calculateInsurance(){
        return InsuranceFee;
    }

    public int getInsuranceFee() {
        return InsuranceFee;
    }

    public abstract int calculateFee();

    public String getInfo() {
        return code + " | " + weight + " kg | Biaya: Rp" + calculateFee();
    }

    public String getTrackingStatus(){
        return getInfo();

  }

}