package model;

public record Order(int id, int customerId, String productName, double amount) {
}
