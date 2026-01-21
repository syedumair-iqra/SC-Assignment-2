public class DiscountService {

    public double applyDiscount(UserType userType, double amount) {
        switch (userType) {
            case PREMIUM:
                return amount - 10;
            case VIP:
                return amount - 5;
            default:
                return amount;
        }
    }
}
