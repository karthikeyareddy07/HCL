import java.util.concurrent.CompletableFuture;

public class ParallelOrderBilling {
    public static void main(String[] args) {

        CompletableFuture<Integer> foodprice = CompletableFuture.supplyAsync(() -> {
            System.out.println("Calculating food price...");
            return 490;
        });

        CompletableFuture<Double> finalprice = foodprice.thenApply(price -> {
            return price + (price * 5 / 100.0);
        });

        CompletableFuture<Void> display = finalprice.thenAccept(amount -> {
            System.out.println("Food price after 5% tax: " + amount);
        });

        CompletableFuture<Double> delivery = CompletableFuture.supplyAsync(() -> {
            System.out.println("Adding delivery charges...");
            return 50.0;
        });

        CompletableFuture<Double> totalprice = finalprice.thenCombine(delivery, (food, charge) -> {
            return food + charge;
        });

        // Wait for both display and totalprice futures to complete
        CompletableFuture.allOf(display, totalprice).join();
        System.out.println("Total bill amount: " + totalprice.join());
    }
}