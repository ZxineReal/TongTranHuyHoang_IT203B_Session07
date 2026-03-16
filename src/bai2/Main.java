package bai2;

public class Main {
    public static void main(String[] args) {

        double total = 1000000;

        OrderCalculator order1 = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Sau giảm 10%: " + order1.calculateTotal(total));

        OrderCalculator order2 = new OrderCalculator(new FixedDiscount(50000));
        System.out.println("Sau giảm 50.000: " + order2.calculateTotal(total));

        OrderCalculator order3 = new OrderCalculator(new NoDiscount());
        System.out.println("Không giảm: " + order3.calculateTotal(total));

        OrderCalculator order4 = new OrderCalculator(new HolidayDiscount());
        System.out.println("Holiday giảm 15%: " + order4.calculateTotal(total));
    }
}