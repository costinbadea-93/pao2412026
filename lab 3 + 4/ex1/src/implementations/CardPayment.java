package implementations;

import contracts.Payment;

public class CardPayment implements Payment {
    private double amount;
    private String shopName;

    public CardPayment(double amount, String shopName) {
        this.amount = amount;
        this.shopName = shopName;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public String getReceiver() {
        return shopName;
    }
}
