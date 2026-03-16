package bai3;

public class PaymentProcessor {

    public void process(PaymentMethod payment, double amount) {

        if (payment instanceof CODPayable) {
            ((CODPayable) payment).processCOD(amount);
        }

        else if (payment instanceof CardPayable) {
            ((CardPayable) payment).processCreditCard(amount);
        }

        else if (payment instanceof EWalletPayable) {
            ((EWalletPayable) payment).processMomo(amount);
        }
    }
}
