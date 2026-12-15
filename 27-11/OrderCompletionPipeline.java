import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class OrderCompletionPipeline {
    public static void main(String[] args) {
        int quantity = args.length == 0 ? 2 : Integer.parseInt(args[0]);
        CompletableFuture<String> orderStatus = findOrder(704, quantity)
                .thenCompose(OrderCompletionPipeline::reserveInventory)
                .thenApply(order -> "Order " + order.id + " for "
                        + order.item + " is ready for delivery.")
                .exceptionally(OrderCompletionPipeline::failureMessage);

        System.out.println(orderStatus.join());
    }

    private static CompletableFuture<Order> findOrder(int orderId, int quantity) {
        return CompletableFuture.supplyAsync(
                () -> new Order(orderId, "Wireless keyboard", quantity));
    }

    private static CompletableFuture<Order> reserveInventory(Order order) {
        return CompletableFuture.supplyAsync(() -> {
            if (order.quantity <= 0) {
                throw new IllegalArgumentException("Requested quantity must be positive.");
            }
            if (order.quantity > 5) {
                throw new IllegalStateException("Requested quantity is unavailable");
            }
            return order;
        });
    }

    private static String failureMessage(Throwable error) {
        Throwable cause = error instanceof CompletionException && error.getCause() != null
                ? error.getCause()
                : error;
        return "Order could not be completed: " + cause.getMessage();
    }

    private static final class Order {
        private final int id;
        private final String item;
        private final int quantity;

        private Order(int id, String item, int quantity) {
            this.id = id;
            this.item = item;
            this.quantity = quantity;
        }
    }
}