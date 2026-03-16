package bai56;

public class MobileAppFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(15); // giảm cho lần đầu
    }

    public PaymentMethod createPayment() {
        return new MomoPayment();
    }

    public NotificationService createNotification() {
        return new PushNotification();
    }
}