
import java.util.concurrent.*;

public class RunCal {
    public static void main(String[] args) throws Exception {

        Runnable task = () -> {
            System.out.println("Runnable task executing");
        };

        Thread thread = new Thread(task);

        thread.start();
        thread.join();

        System.out.println("Thread alive: " + thread.isAlive());

        Callable<Integer> callable = () -> {
            return 100 + 200;
        };

        ExecutorService executor =
            Executors.newSingleThreadExecutor();

        try {
            Future<Integer> future = executor.submit(callable);

            int result = future.get();

            System.out.println("Callable result: " + result);
            System.out.println("Task completed: " + future.isDone());
            System.out.println("Task cancelled: " + future.isCancelled());
        } finally {
            executor.shutdown();
        }
    }
}

