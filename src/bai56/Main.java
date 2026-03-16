package bai56;

import java.util.*;

public class Main {

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailNotification();

        OrderService service = new OrderService(repo, notify);

        while(true){

            System.out.println("\n===== MENU =====");
            System.out.println("1.Thêm sản phẩm");
            System.out.println("2.Thêm khách hàng");
            System.out.println("3.Tạo đơn hàng (bài cũ)");
            System.out.println("4.Xem đơn hàng");
            System.out.println("5.Tính doanh thu");
            System.out.println("6.Chọn kênh bán & tạo đơn (bài mới)");
            System.out.println("0.Thoát");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    products.add(new Product("SP01","Laptop",15000000,"Điện tử"));
                    System.out.println("Đã thêm sản phẩm SP01");
                    break;

                case 2:
                    customers.add(new Customer("Nguyễn Văn A",
                            "a@email.com","012345"));
                    System.out.println("Đã thêm khách hàng");
                    break;

                case 3:
                    // ===== BÀI CŨ =====
                    Customer c = customers.get(0);
                    Product p = products.get(0);

                    List<OrderItem> items = new ArrayList<>();
                    items.add(new OrderItem(p,1));

                    Order order = new Order("ORD001",c,items);

                    DiscountStrategy discount =
                            new PercentageDiscount(10);

                    PaymentMethod payment =
                            new CreditCardPayment();

                    service.createOrder(order,discount,payment);
                    orders.add(order);

                    break;

                case 4:
                    System.out.println("Danh sách đơn hàng:");
                    for(Order o : orders){
                        System.out.println(o.getId() + " - "
                                + o.getCustomer().getName()
                                + " - " + o.getTotal());
                    }
                    break;

                case 5:
                    double total = 0;
                    for(Order o : orders){
                        total += o.getTotal();
                    }
                    System.out.println("Tổng doanh thu: " + total);
                    break;

                case 6:

                    System.out.println("Chọn kênh bán:");
                    System.out.println("1.Website");
                    System.out.println("2.Mobile App");
                    System.out.println("3.POS");

                    int channel = sc.nextInt();

                    SalesChannelFactory factory = null;

                    if(channel==1){
                        factory = new WebsiteFactory();
                        System.out.println("Bạn đã chọn kênh Website");
                    }
                    else if(channel==2){
                        factory = new MobileAppFactory();
                        System.out.println("Bạn đã chọn kênh Mobile App");
                    }
                    else if(channel==3){
                        factory = new StorePOSFactory();
                        System.out.println("Bạn đã chọn kênh POS");
                    }

                    Customer c2 = customers.get(0);
                    Product p2 = products.get(0);

                    List<OrderItem> items2 = new ArrayList<>();
                    items2.add(new OrderItem(p2,1));

                    Order order2 = new Order("ORD002",c2,items2);

                    service.createOrder(order2, factory);

                    orders.add(order2);

                    break;

                case 0:
                    return;
            }
        }
    }
}

