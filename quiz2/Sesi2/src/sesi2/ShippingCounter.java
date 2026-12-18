public class ShippingCounter {
    private Shipment[] items = new Shipment[10];
    private int count = 0;
    private PaymentMethod paymentMethod;

    public void addShipment(Shipment item) {
        items[count] = item;
        count++;
    }

    public ShippingCounter(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public int getCount() {
        return count;
    }

    public Shipment getItem(int index) {
        return items[index];
    }

    public int getTotalFee() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].calculateFee();
        }
        return total;
    }


  public int checkout() {
        return paymentMethod.charge(getTotalFee());
    }

    public int getMemberDiscount(Shipment item) {
        int fee = item.calculateFee();
        if (item instanceof ExpressShipment) {
            return fee * 10 / 100;
        } else if (item instanceof CargoShipment) {
            return fee * 5 / 100;
        } else if (item instanceof SameDayShipment) {
            return fee * 15 / 100; // Diskon member Same Day 15%
        } else {
            return 0; // Reguler 0%
        }
    }
}

