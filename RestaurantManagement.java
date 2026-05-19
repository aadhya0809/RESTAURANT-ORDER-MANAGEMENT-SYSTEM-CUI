import java.util.ArrayList;

public class RestaurantManagement {
    ArrayList<Order> orderList = new ArrayList<>();

    public void addOrder(Order o) {
        orderList.add(o);
    }

    public void displayOrders() {
        if (orderList.size() == 0) {
            System.out.println("No orders right now.");
        } else {
            for (int i = 0; i < orderList.size(); i++) {
                Order o = orderList.get(i);
                System.out.println("Order ID: " + o.getOrderId());
                System.out.println("Customer Name: " + o.getCustomerName());
                System.out.println("Item Name: " + o.getItemName());
                System.out.println("Quantity: " + o.getQuantity());
                System.out.println("Price: " + o.getPrice());
                System.out.println("Total Amount: " + o.getTotalAmount());
                System.out.println("---------------------------");
            }
        }
    }

    public void updateOrder(int id, String newItem, int newQty, double newPrice) {
        for (int i = 0; i < orderList.size(); i++) {
            Order o = orderList.get(i);
            if (o.getOrderId() == id) {
                o.setItemName(newItem);
                o.setQuantity(newQty);
                o.setPrice(newPrice);
                System.out.println("Order updated successfully.");
                return;
            }
        }
        System.out.println("Order not found.");
    }

    public void deleteOrder(int id) {
        for (int i = 0; i < orderList.size(); i++) {
            Order o = orderList.get(i);
            if (o.getOrderId() == id) {
                orderList.remove(i);
                System.out.println("Order deleted successfully.");
                return;
            }
        }
        System.out.println("Order not found.");
    }
}
