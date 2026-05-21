package repository;

import exceptions.DatabaseOperationException;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements Repository<Customer> {

    private final Connection connection;

    public CustomerRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Customer customer) {
        String sql = "INSERT INTO customers (id, name, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, customer.id());
            stmt.setString(2, customer.name());
            stmt.setString(3, customer.email());
            stmt.executeUpdate();
        }catch (SQLException e){
            throw new DatabaseOperationException("Failed to save customer: " + customer.name(), e);
        }
    }

    @Override
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT id, name, email FROM customers";

        try(Statement stmt =  connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to fetch customers", e);
        }
        return customers;
    }
}
