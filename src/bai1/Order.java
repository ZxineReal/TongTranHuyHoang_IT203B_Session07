package bai1;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private Customer customer;
    private List<Product> danhSachSanPham;
    private double total;

    public Order() {
    }

    public Order(String orderId, Customer customer, List<Product> danhSachSanPham, double total) {
        this.orderId = orderId;
        this.customer = customer;
        this.danhSachSanPham = danhSachSanPham;
        this.total = total;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getDanhSachSanPham() {
        return danhSachSanPham;
    }

    public void setDanhSachSanPham(List<Product> danhSachSanPham) {
        this.danhSachSanPham = danhSachSanPham;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
