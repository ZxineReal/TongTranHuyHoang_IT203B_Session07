package bai1;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Product sp1 = new Product("SP01", "Laptop ", 15000000);
        Product sp2 = new Product("SP02", "Chuột  ", 300000);
        System.out.println("Đã thêm sản phẩm SP01, SP02");

        Customer nva = new Customer("Nguyễn Văn A", " a@example.com", "Hà Nội");

        System.out.println("Đã thêm khách hàng");

        List<Product> listPO1 = new ArrayList<Product>();
        listPO1.add(sp1);
        listPO1.add(sp2);
        listPO1.add(sp2);

        OrderCalculator oc = new OrderCalculator();
        Order o1 = new Order("ORD001",nva,listPO1,0);
        System.out.println("Đơn hàng ORD001 đã được tạo");

        System.out.println("Tổng tiền: "+ NumberFormat.getNumberInstance().format(oc.calculateTotal(o1)));

        OrderRepository repo = new OrderRepository();
        repo.saveOrder(o1);
        System.out.println("Đã lưu đơn hàng "+o1.getOrderId());

        EmailService es = new EmailService();
        es.sendEmail(o1);
    }
}
