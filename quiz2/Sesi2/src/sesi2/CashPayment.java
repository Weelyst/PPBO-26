public class CashPayment implements PaymentMethod {
    @Override
    public String getName() {
        return "Cash";
    }

    @Override
    public int charge(int amount) {
        return amount;
    }
    
}
