
import java.util.concurrent.*;

public class Cancell {
    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            Future<?> future = executor.submit(() -> {
                try {
                    for (int i = 1; i <= 10; i++) {
                        System.out.println("Task running: " + i);
                        Thread.sleep(1000);
                    }
                } catch (InterruptedException e) {
                    System.out.println("Task interrupted");
                    Thread.currentThread().interrupt();
                }
            });

            Thread.sleep(2500);

            boolean result = future.cancel(true);

            System.out.println("Cancel successful: " + result);
            System.out.println("Is cancelled: " + future.isCancelled());
            System.out.println("Is done: " + future.isDone());

        } finally {
            executor.shutdown();
        }
    }
}
