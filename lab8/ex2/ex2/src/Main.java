import exceptions.DatabaseOperationException;
import model.Customer;
import model.CustomerSummary;
import model.Order;
import repository.Repository;
import service.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class Main {

     private static final String DB_URL = "jdbc:mysql://localhost:3306/mydatabase";
     private static final String DB_USER = "root";
     private static final String DB_PASSWORD = "root";

    public static void main(String[] args) {
        try(Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            System.out.println("Connected to the database successfully.\n");

            Repository<Customer> customerRepo = new repository.CustomerRepository(connection);
            Repository<Order> orderRepo = new repository.OrderRepository(connection);

//            initData(customerRepo, orderRepo);
            System.out.println("Data initialized successfully.");

            List<Customer> customers = customerRepo.findAll();
            List<Order> orders = orderRepo.findAll();
            List<CustomerSummary> report = Service.printInConsole(customers, orders);
            Service.generateReport(report);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

    }


    private static void initData(Repository<Customer> customerRepo, Repository<Order> orderRepo) {
        try{
            customerRepo.save(new Customer(1, "Alice", "alice@gmail.com"));
            customerRepo.save(new Customer(2, "Bob", "bob@gmail.com"));

            orderRepo.save(new Order(101, 1, "Laptop", 1200.00));
            orderRepo.save(new Order(102, 1, "Mouse", 25.00));
            orderRepo.save(new Order(103, 2, "Keyboard", 45.00));

        }catch (DatabaseOperationException e) {
                System.err.println("Error initializing data: " + e.getMessage());
        }
    }
}