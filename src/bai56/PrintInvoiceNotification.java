package bai56;

public class PrintInvoiceNotification implements NotificationService {

    public void send(String message) {
        System.out.println("In hóa đơn giấy: " + message);
    }
}