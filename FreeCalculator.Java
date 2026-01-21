public class FeeCalculator {

    private static final double BASE_FEE_A = 10;
    private static final double BASE_FEE_B = 20;

    public double calculateTotal(int quantity, double price) {
        if (quantity <= 0 || price <= 0) {
            throw new IllegalArgumentException("Invalid quantity or price");
        }
        return quantity * price + BASE_FEE_A + BASE_FEE_B;
    }
}
