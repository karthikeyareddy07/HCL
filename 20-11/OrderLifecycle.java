import java.util.concurrent.CountDownLatch;

public class OrderLifecycle {
    public static void main(String[] args) {
        CountDownLatch orderPlaced = new CountDownLatch(1);
        CountDownLatch foodPrepared = new CountDownLatch(1);

        Thread placement = new Thread(() -> {
            System.out.println("Order received");
            orderPlaced.countDown();
        }, "order-placement");

        Thread preparation = new Thread(() -> {
            try {
                orderPlaced.await();
                System.out.println("Restaurant prepared the food");
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            } finally {
                foodPrepared.countDown();
            }
        }, "food-preparation");

        Thread delivery = new Thread(() -> {
            try {
                foodPrepared.await();
                System.out.println("Order delivered");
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
