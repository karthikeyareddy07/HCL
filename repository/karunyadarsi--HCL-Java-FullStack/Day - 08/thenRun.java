import java.util.concurrent.CompletableFuture;

public class thenRun {
    public static void main(String[] args) {

        CompletableFuture<String> result = CompletableFuture.supplyAsync(() -> {
            return "ORDER20";
        }).thenCompose(id -> {
            return CompletableFuture.supplyAsync(() -> {
                return "Order ID is: " + id;
            });
        });

        System.out.println(result.join());
    }
}
