import java.util.concurrent.*;
public class Main {
    public static void main(String[] args) throws Exception{
        Runnable task1= ()->{
            System.out.println("Runnable task......");
        };
        Callable<Integer>task2=()->{
            System.out.println("Callable task......");
            return 100+200;
        };
        ExecutorService executor=Executors.newSingleThreadExecutor();
    executor.submit(task1);
    Future<Integer> result=executor.submit(task2);
    System.out.println(result.get());
    executor.shutdown();



     Callable<Integer> task = () -> {
            System.out.println("Callable task running...");
            Thread.sleep(3000);
            return 100 + 200;
        };

        Future<Integer> res = executor.submit(task);

        System.out.println("Is Done: " + res.isDone());
        result.cancel(true);
        System.out.println("Is Cancelled: " + res.isCancelled());
        System.out.println("Is Done: " + res.isDone());
        executor.shutdown();

        

        CompletableFuture<Integer> task4 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Calculating...");
            return 100 + 200;
        });

        System.out.println(task4.get());
    }
}