package service;

import contracts.Payment;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class PaymentEngine {
    public void processAll(List<Payment> payments, Predicate<Payment> validator, Consumer<Payment> notifier){
        for (Payment payment : payments) {
            if (validator.test(payment)) {
                double finalAmount = payment.getAmount() + payment.calculateCommission();

                System.out.println("----Procesare Tranzactie----");
                System.out.println("Catre: " + payment.getReceiver());
                System.out.println("Total(cu comisioane) de platit: " + finalAmount);
                System.out.println("Chitanta: " + payment.getReceipt());

                notifier.accept(payment);
            }else {
                System.out.println("Tranzactie esuata pentru: " + payment.getReceiver());
            }
        }

    }
}
