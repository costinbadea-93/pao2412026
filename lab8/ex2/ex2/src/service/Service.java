package service;

import model.Customer;
import model.CustomerSummary;
import model.Order;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Service {

    private static final String REPORT_FILE_PATH = "report.txt";

    public static List<CustomerSummary> printInConsole(List<Customer> allCustomers, List<Order> allOrders) {
        List<CustomerSummary> report = allCustomers.stream().map(cust -> {
                    List<Order> orders = allOrders.stream().filter(order -> order.customerId() == cust.id()).toList();

                    double totalSpent = orders.stream().mapToDouble(Order::amount).sum();

                    List<String> productNames = orders.stream().map(order -> "Item: " + order.productName()).toList();
                    return new CustomerSummary(cust.name(), totalSpent, productNames);

                }).filter(summ -> summ.totalSpent() > 0)
                .sorted((s1, s2) -> Double.compare(s2.totalSpent(), s1.totalSpent()))
                .toList();

        report.forEach(summary -> {
            System.out.printf("Customer: %s | Total Spent: $%.2f%n", summary.customerName(), summary.totalSpent());
            System.out.println("  Products: " + String.join(", ", summary.products()));
        });

        return report;
    }

    public static void generateReport(List<CustomerSummary> report) {
        try (FileWriter fw = new FileWriter(REPORT_FILE_PATH);
             PrintWriter writer = new PrintWriter(fw)) {

            writer.println("=============================================");
            writer.println("         E-COMMERCE BUSINESS REPORT          ");
            writer.println("=============================================");
            writer.println("Generated on: " + new java.util.Date());
            writer.println();

            for (CustomerSummary summary : report) {
                writer.printf("Customer: %s | Total Spent: $%.2f%n", summary.customerName(), summary.totalSpent());
                writer.println("  Products: " + String.join(", ", summary.products()));
                writer.println("---------------------------------------------");
            }

        } catch (IOException e) {
            System.err.println("Error writing report: " + e.getMessage());
        }
    }

}
