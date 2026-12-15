import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class CartOrderProcessor {
    public static void main(String[] args) {
        String customer = "Asha";
        int customerAge = 21;
        int quantity = 1;
        BigDecimal unitPrice = new BigDecimal("749.55");

        Predicate<Integer> mayPlaceOrder = age -> age >= 18;
        Function<BigDecimal, BigDecimal> applyDiscount =
                amount -> amount.multiply(new BigDecimal("0.10"));
        Consumer<String> confirmOrder =
                name -> System.out.println("Order confirmed for " + name);
        Supplier<String> createOrderId =
                () -> UUID.randomUUID().toString().substring(0, 8).toUpperCase(Locale.ROOT);

        if (!mayPlaceOrder.test(customerAge)) {
            System.out.println("Customer must be at least 18 to place an order.");
            return;
        }

        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal discount = applyDiscount.apply(subtotal).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.subtract(discount).setScale(2, RoundingMode.HALF_UP);

        confirmOrder.accept(customer);
        System.out.println("Order ID: " + createOrderId.get());
        System.out.println("Subtotal: $" + subtotal.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Discount: $" + discount.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Total: $" + total);
    }
}
