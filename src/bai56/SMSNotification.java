package bai56;

public class SMSNotification implements NotificationService {

    public void send(String message) {
        System.out.println("Gửi SMS: " + message);
    }
}
