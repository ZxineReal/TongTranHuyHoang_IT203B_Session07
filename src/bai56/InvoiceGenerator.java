package bai56;

public class InvoiceGenerator {

    public static void generate(Order order, double finalAmount) {

        System.out.println("===== HÓA ĐƠN =====");
        System.out.println("Khách: " + order.getCustomer().getName());
        System.out.println("Tổng tiền: " + order.getTotal());
        System.out.println("Cần thanh toán: " + finalAmount);
    }
}
