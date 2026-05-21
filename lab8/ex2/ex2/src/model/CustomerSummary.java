package model;

import java.util.List;

public record CustomerSummary(String customerName, double totalSpent, List<String> products) {
}
