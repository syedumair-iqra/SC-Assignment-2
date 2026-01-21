public class Main {

    public static void main(String[] args) {

        SettingsService settings = new SettingsService();
        settings.loadSettings();

        Order order = new Order(
                "Ali",
                101,
                2,
                999.99,
                true
        );

        FeeCalculator feeCalculator = new FeeCalculator();
        DiscountService discountService = new DiscountService();
        ShippingService shippingService = new ShippingService();
        LoggerService logger = new LoggerService();
        NotificationService notifier = new NotificationService();

        logger.log("Order started for " + order.getUserName());

        double total = feeCalculator.calculateTotal(
                order.getQuantity(),
                order.getPrice()
        );

        total = discountService.applyDiscount(settings.getUserType(), total);

        System.out.println("Order processed for user: " + order.getUserName());
        System.out.println("Product ID: " + order.getProductId());
        System.out.println("Total Bill: " + total);

        int shipping = shippingService.calculateShippingCost(35);
        System.out.println("Shipping Cost: " + shipping);

        logger.log("Order completed for " + order.getUserName());
        logger.exportLogs();

        notifier.notifyUser(
                order.getUserName(),
                "Your order has been processed successfully!"
        );
    }
}
