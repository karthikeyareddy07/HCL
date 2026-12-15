
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EcommerceOrderAnalytics {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Ravi", "Laptop", "Electronics", new BigDecimal("55000.99"), "Delivered", "Vijayawada"),
            new Order(102, "Kiran", "Mobile", "Electronics", new BigDecimal("25000.25"), "Pending", "Guntur"),
            new Order(103, "Sai", "Shoes", "Fashion", new BigDecimal("3000.50"), "Delivered", "Hyderabad"),
            new Order(104, "Arjun", "Watch", "Fashion", new BigDecimal("5000.00"), "Cancelled", "Guntur"),
            new Order(105, "Rahul", "TV", "Electronics", new BigDecimal("40000.10"), "Delivered", "Vijayawada"),
            new Order(106, "Teja", "Bag", "Fashion", new BigDecimal("2000.75"), "Pending", "Hyderabad")
        );

        System.out.println("\n1. FILTER ORDERS:");
        orders.stream()
              .filter(o -> o.amount.compareTo(new BigDecimal("5000.00")) > 0
                      && o.status.equals("Delivered"))
              .forEach(System.out::println);

        System.out.println("\n2. SORT BY AMOUNT:");
        orders.stream()
              .sorted(Comparator.comparing(o -> o.amount))
              .forEach(System.out::println);

        System.out.println("\n3. HIGHEST AND LOWEST:");
        BigDecimal highest = orders.stream()
                .map(o -> o.amount)
                .max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);

        BigDecimal lowest = orders.stream()
                .map(o -> o.amount)
                .min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);

        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

        System.out.println("\n4. TOTAL SALES:");
        BigDecimal total = orders.stream()
                .map(o -> o.amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total Sales: " + total);

        System.out.println("\n5. TOTAL ORDERS:");
        long count = orders.stream().count();
        System.out.println("Number of Orders: " + count);

        System.out.println("\n6. GROUP BY CATEGORY:");
        Map<String, List<Order>> categoryGroup =
                orders.stream()
                      .collect(Collectors.groupingBy(o -> o.category));

        categoryGroup.forEach((key, value) ->
                System.out.println(key + " : " + value));

        System.out.println("\nGROUP BY CITY:");
        Map<String, List<Order>> cityGroup =
                orders.stream()
                      .collect(Collectors.groupingBy(o -> o.city));

        cityGroup.forEach((key, value) ->
                System.out.println(key + " : " + value));

        System.out.println("\n7. AVERAGE ORDER AMOUNT:");
        BigDecimal average = count == 0 ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);

        System.out.println("Average: " + average);

        System.out.println("\n8. COUNT BY STATUS:");
        Map<String, Long> statusCount =
                orders.stream()
                      .collect(Collectors.groupingBy(
                          o -> o.status,
                          Collectors.counting()
                      ));

        statusCount.forEach((key, value) ->
                System.out.println(key + " : " + value));
    }

    private static final class Order {
        private final int orderId;
        private final String customerName;
        private final String product;
        private final String category;
        private final BigDecimal amount;
        private final String status;
        private final String city;

        private Order(int orderId, String customerName, String product,
                      String category, BigDecimal amount, String status, String city) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.product = product;
            this.category = category;
            if (amount == null || amount.signum() < 0) {
                throw new IllegalArgumentException("Order amount must not be negative.");
            }
            this.amount = amount;
            this.status = status;
            this.city = city;
        }

        @Override
        public String toString() {
            return orderId + " " + customerName + " " + product + " "
                    + category + " " + amount + " " + status + " " + city;
        }
    }
}
