package bai56;

public class OrderService {

    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository,
                        NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(Order order,
                            DiscountStrategy discount,
                            PaymentMethod payment) {

        double total = order.getTotal();

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        repository.save(order);

        notification.send("Đơn hàng " + order.getId() + " đã được tạo");

        InvoiceGenerator.generate(order, finalAmount);
    }


    public void createOrder(Order order,
                            SalesChannelFactory factory) {

        DiscountStrategy discount = factory.createDiscount();

        PaymentMethod payment = factory.createPayment();

        NotificationService notify = factory.createNotification();

        double total = order.getTotal();

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        repository.save(order);

        notify.send("Đơn hàng " + order.getId() + " thành công");

        InvoiceGenerator.generate(order, finalAmount);
    }
}

