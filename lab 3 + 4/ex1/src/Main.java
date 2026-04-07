import contracts.Payment;
import service.PaymentEngine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    List<Payment> tranzactii = List.of(
            new implementations.CardPayment(150.0, "Amazon"),
            new implementations.CryptoPayment(1.0, 0.2, "1XyZ9W8v7U6t5S4r3Q2p"),
            new implementations.CardPayment(100.0, "Google")
    );

    PaymentEngine paymentEngine = new PaymentEngine();
    Predicate<Payment> validator = payment -> payment.getAmount() > 10;
    Consumer<Payment> logger = payment -> System.out.println("[LOG] -> Tranzactie procesata pentru: " + payment.getReceiver());

    paymentEngine.processAll(tranzactii, validator, logger);
}
