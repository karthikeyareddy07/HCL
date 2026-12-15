
import java.util.concurrent.CompletableFuture;

public class Completion {
    public static void main(String[] args) {

        CompletableFuture<Integer> foodPrice =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Getting food price");
                return 500;
            });

        CompletableFuture<Double> finalPrice =
            foodPrice.thenApply(price -> {
                return price + (price * 5 / 100.0);
            });

        CompletableFuture<Double> delivery =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Getting delivery charges");
                return 50.0;
            });

        CompletableFuture<Double> totalPrice =
            finalPrice.thenCombine(delivery, (food, charge) -> {
                return food + charge;
            });

        CompletableFuture<String> order =
            totalPrice.thenCompose(total ->
                CompletableFuture.supplyAsync(() ->
                    "Order confirmed. Bill amount: " + total
                )
            );

        CompletableFuture<Void> display =
            order.thenAccept(message -> {
                System.out.println(message);
            });

        CompletableFuture<String> safeOrder =
            order.exceptionally(ex -> "Order failed");

        System.out.println(safeOrder.join());
        display.join();
    }
}

