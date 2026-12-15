public class Day4 {
    public static void main(String[] args) throws InterruptedException {
        Runnable processOrder = () ->
            System.out.println(Thread.currentThread().getName() + " is processing an order");

        Thread firstOrder = new Thread(processOrder, "Order-1");
        Thread secondOrder = new Thread(processOrder, "Order-2");

        System.out.println("Main thread: " + Thread.currentThread().getName());
        System.out.println("Default priority: " + firstOrder.getPriority());

        firstOrder.start();
        secondOrder.start();

        firstOrder.join();
        secondOrder.join();

        System.out.println("All orders have been processed");
    }
}
