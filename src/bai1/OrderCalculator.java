package bai1;

public class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0.0;
        for (Product product : order.getDanhSachSanPham()) {
            total += product.getPrice();
        }
        return total;
    }
}
