package contracts;

import java.util.UUID;

public interface Payment {
    double getAmount();
    String getReceiver();

    default double calculateCommission() {
        return getAmount() * 0.05; // Example commission calculation
    }

    default String getReceipt() {
        return "REC- "+ UUID.randomUUID().toString().substring(0,8);
    }
}
