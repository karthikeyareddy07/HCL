
package Assignments;

import java.util.*;
import java.util.stream.Collectors;

class Order {
    private int orderId;
    private String customerName;
    private String product;
    private String category;
    private double amount;
    private String status;
    private String deliveryCity;

    public Order(int orderId, String customerName, String product,
                 String category, double amount, String status, String deliveryCity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.deliveryCity = deliveryCity;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProduct() {
        return product;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
               ", Customer: " + customerName +
               ", Product: " + product +
               ", Category: " + category +
               ", Amount: " + amount +
               ", Status: " + status +
               ", City: " + deliveryCity;
    }
}

public class ECommerceOrderSystem {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Alice", "Laptop", "Electronics", 1200, "Delivered", "New York"),
            new Order(102, "Bob", "Headphones", "Electronics", 150, "Pending", "Chicago"),
            new Order(103, "Charlie", "Running Shoes", "Footwear", 90, "Delivered", "New York"),
            new Order(104, "Diana", "Coffee Maker", "Home Appliances", 85, "Cancelled", "Boston"),
            new Order(105, "Eve", "Smartphone", "Electronics", 800, "Delivered", "Chicago"),
            new Order(106, "Frank", "Winter Jacket", "Apparel", 200, "Delivered", "Boston")
        );

        System.out.println("1. Delivered orders above 100");

        orders.stream()
              .filter(o -> o.getAmount() > 100 && o.getStatus().equalsIgnoreCase("Delivered"))
              .forEach(System.out::println);

        System.out.println("\n2. Orders sorted by amount");

        orders.stream()
              .sorted(Comparator.comparingDouble(Order::getAmount))
              .forEach(System.out::println);

        System.out.println("\n3. Highest and lowest orders");

        Order highest = orders.stream()
                .max(Comparator.comparingDouble(Order::getAmount))
                .orElse(null);

        Order lowest = orders.stream()
                .min(Comparator.comparingDouble(Order::getAmount))
                .orElse(null);

        if (highest != null) {
            System.out.println("Highest: " + highest.getProduct() + " - " + highest.getAmount());
        }

        if (lowest != null) {
            System.out.println("Lowest: " + lowest.getProduct() + " - " + lowest.getAmount());
        }

        System.out.println("\n4. Total sales");

        double totalSales = orders.stream()
                .mapToDouble(o -> o.getAmount())
                .sum();

        System.out.println("Total Sales: " + totalSales);

        System.out.println("\n5. Total orders");

        long count = orders.stream().count();

        System.out.println("Total Orders: " + count);

        System.out.println("\n6. Orders grouped by category");

        Map<String, List<Order>> byCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::getCategory));

        byCategory.forEach((category, list) ->
                System.out.println(category + ": " + list.size()));

        System.out.println("\nOrders grouped by city");

        Map<String, List<Order>> byCity = orders.stream()
                .collect(Collectors.groupingBy(Order::getDeliveryCity));

        byCity.forEach((city, list) ->
                System.out.println(city + ": " + list.size()));

        System.out.println("\n7. Average order amount");

        double average = orders.stream()
                .mapToDouble(o -> o.getAmount())
                .average()
                .orElse(0);

        System.out.println("Average Amount: " + average);
    }
}
