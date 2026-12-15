import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class OrderLifecycle {
    public static void main(String[] args) {
        CountDownLatch orderPlaced = new CountDownLatch(1);
        CountDownLatch foodPrepared = new CountDownLatch(1);
        AtomicBoolean preparationSucceeded = new AtomicBoolean(false);

        Thread placement = new Thread(() -> {
            System.out.println("Order received");
            orderPlaced.countDown();
        }, "order-placement");

        Thread preparation = new Thread(() -> {
            try {
                orderPlaced.await();
                System.out.println("Restaurant prepared the food");
                preparationSucceeded.set(true);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            } finally {
                foodPrepared.countDown();
            }
        }, "food-preparation");

        Thread delivery = new Thread(() -> {
            try {
                foodPrepared.await();
                if (preparationSucceeded.get()) {
                    System.out.println("Order delivered");
                } else {
                    System.out.println("Delivery cancelled because preparation did not complete.");
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "delivery");

        placement.start();
        preparation.start();
        delivery.start();

        try {
            placement.join();
            preparation.join();
            delivery.join();
        } catch (InterruptedException exception) {
            placement.interrupt();
            preparation.interrupt();
            delivery.interrupt();
            Thread.currentThread().interrupt();
        }
    }
}
