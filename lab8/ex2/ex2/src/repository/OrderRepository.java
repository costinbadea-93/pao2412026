package repository;

import exceptions.DatabaseOperationException;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements Repository<Order>{

    private final Connection connection;

    public OrderRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Order entity) {
        String sql = "INSERT INTO orders (id, customer_id, product_name, amount) VALUES (?, ?, ?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, entity.id());
            stmt.setInt(2, entity.customerId());
            stmt.setString(3, entity.productName().trim().toUpperCase());
            stmt.setDouble(4, entity.amount());
            stmt.executeUpdate();
        } catch (SQLException e) {
           throw new DatabaseOperationException("Failed to save order ID: " + entity.id(), e);
        }
    }

    @Override
    public List<Order> findAll() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT id, customer_id, product_name, amount FROM orders";

        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getString("product_name"),
                        rs.getDouble("amount")));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to fetch orders", e);
        }

        return orders;
    }
}
