public class Order {

    private String userName;
    private int productId;
    private int quantity;
    private double price;
    private boolean urgent;

    public Order(String userName, int productId, int quantity, double price, boolean urgent) {
        this.userName = userName;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.urgent = urgent;
    }

    public int getQuantity() {
        return urgent ? quantity + 1 : quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getUserName() {
        return userName;
    }

    public int getProductId() {
        return productId;
    }
}
