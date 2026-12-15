import java.util.concurrent.CompletableFuture;

public class day7 {
    public static void main(String[] args) {
        CompletableFuture<Void> preparation = CompletableFuture.runAsync(
            () -> System.out.println("Preparing the order")
        );

        CompletableFuture<Double> foodPrice = CompletableFuture.supplyAsync(() -> 500.0);
        CompletableFuture<Double> deliveryCharge = CompletableFuture.supplyAsync(() -> 50.0);

        CompletableFuture<Double> priceWithTax = foodPrice.thenApply(
            price -> price + (price * 5 / 100.0)
        );

        CompletableFuture<Double> totalPrice = priceWithTax.thenCombine(
            deliveryCharge,
            Double::sum
        );

        CompletableFuture<Void> displayTotal = totalPrice.thenAccept(
            amount -> System.out.println("Total price: " + amount)
        );

        CompletableFuture.allOf(preparation, displayTotal).join();
    }
}
