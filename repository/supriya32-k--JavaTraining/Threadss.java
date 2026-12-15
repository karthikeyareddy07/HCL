
import java.util.concurrent.*;

public class Threadss {
    public static void main(String[] args) throws Exception {

        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        Runnable task1 = () -> {
            System.out.println("Task 1: " +
                Thread.currentThread().getName());
        };

        Runnable task2 = () -> {
            System.out.println("Task 2: " +
                Thread.currentThread().getName());
        };

        Future<?> f1 = executor.submit(task1);
        Future<?> f2 = executor.submit(task2);

        f1.get();
        f2.get();

        executor.shutdown();
    }
}
