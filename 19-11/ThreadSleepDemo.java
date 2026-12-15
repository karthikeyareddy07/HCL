public class ThreadSleepDemo {
    public static void main(String[] args) {
        Thread countdown = new Thread(() -> {
            for (int seconds = 3; seconds > 0; seconds--) {
                System.out.println("Starting in " + seconds);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("Started");
        }, "countdown");

        countdown.start();
        try {
            countdown.join();
        } catch (InterruptedException exception) {
            countdown.interrupt();
            Thread.currentThread().interrupt();
        }
    }
}
