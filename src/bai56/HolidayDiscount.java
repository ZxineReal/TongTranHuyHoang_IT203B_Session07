package bai56;

public class HolidayDiscount implements DiscountStrategy {

    public double applyDiscount(double total) {
        return total * 0.85;
    }
}
