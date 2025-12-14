import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Menu> items;

    public Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }


    public void addItem(Menu item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (Menu item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", items=" + items +
                ", total=" + calculateTotal() +
                '}';
    }
}

