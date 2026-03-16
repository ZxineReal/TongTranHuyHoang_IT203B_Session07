package bai56;

import java.util.List;

public class Order {

    private String id;
    private Customer customer;
    private List<OrderItem> items;

    public Order(String id, Customer customer, List<OrderItem> items) {
        this.id = id;
        this.customer = customer;
        this.items = items;
    }

    public double getTotal() {
        return items.stream().mapToDouble(OrderItem::getTotal).sum();
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
}