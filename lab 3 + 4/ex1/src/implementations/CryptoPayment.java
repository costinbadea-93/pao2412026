package implementations;

import contracts.Payment;

public class CryptoPayment implements Payment {

    private double btcAmount;
    private double exchangeRate;
    private String walletAddress;


    public CryptoPayment(double btcAmount, double exchangeRate, String walletAddress) {
        this.btcAmount = btcAmount;
        this.exchangeRate = exchangeRate;
        this.walletAddress = walletAddress;
    }

    @Override
    public double calculateCommission() {
        return 0.1;
    }

    @Override
    public double getAmount() {
        return btcAmount * exchangeRate;
    }

    @Override
    public String getReceiver() {
        return walletAddress;
    }
}
