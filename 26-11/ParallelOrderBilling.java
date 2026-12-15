import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.CompletableFuture;

public class ParallelOrderBilling {
    public static void main(String[] args) {
        CompletableFuture<BigDecimal> foodPrice = CompletableFuture.supplyAsync(() -> {
            System.out.println("Calculating food price...");
            return new BigDecimal("490.00");
        });

        CompletableFuture<BigDecimal> finalPrice = foodPrice.thenApply(price ->
                price.multiply(new BigDecimal("1.05")).setScale(2, RoundingMode.HALF_UP));

        CompletableFuture<Void> display = finalPrice.thenAccept(amount -> {
            System.out.println("Food price after 5% tax: " + amount);
        });

        CompletableFuture<BigDecimal> delivery = CompletableFuture.supplyAsync(() -> {
            System.out.println("Adding delivery charges...");
            return new BigDecimal("50.00");
        });

        CompletableFuture<BigDecimal> totalPrice =
                finalPrice.thenCombine(delivery, BigDecimal::add);

        CompletableFuture.allOf(display, totalPrice).join();
        System.out.println("Total bill amount: " + totalPrice.join());
    }
}