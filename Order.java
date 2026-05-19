public class Order {
    private int orderId;
    private String customerName;
    private String itemName;
    private int quantity;
    private double price;

    public Order(int id, String name, String item, int qty, double p) {
        orderId = id;
        customerName = name;
        itemName = item;
        quantity = qty;
        price = p;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String item) {
        itemName = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int qty) {
        quantity = qty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double p) {
        price = p;
    }

    public double getTotalAmount() {
        return quantity * price;
    }
}
