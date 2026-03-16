package bai56;

public class EmailNotification implements NotificationService {

    public void send(String message) {
        System.out.println("Gửi email: " + message);
    }
}