import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Day6 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Runnable prepareOrder = () -> System.out.println("Order preparation started");
            Future<?> runnableFuture = executor.submit(prepareOrder);

            Callable<Integer> calculateBill = () -> {
                Thread.sleep(500);
                return 100;
            };
            Future<Integer> billFuture = executor.submit(calculateBill);

            System.out.println("Runnable is done: " + runnableFuture.isDone());
            System.out.println("Bill amount: " + billFuture.get());
            System.out.println("Callable is done: " + billFuture.isDone());

            Future<?> cancellableFuture = executor.submit(() -> {
                try {
                    Thread.sleep(5000);
                    System.out.println("Long-running task completed");
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            });

            System.out.println("Cancellation accepted: " + cancellableFuture.cancel(true));
            System.out.println("Is cancelled: " + cancellableFuture.isCancelled());
        } finally {
            executor.shutdownNow();
        }
    }
}
