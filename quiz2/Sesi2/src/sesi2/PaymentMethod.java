public interface PaymentMethod {
    String getName();
    int charge(int amount);
}