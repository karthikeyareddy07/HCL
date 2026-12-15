import java.util.concurrent.*;
public class threads {
    public static void main(String[] args) throws Exception {
        Thread t1 = new Thread(() -> {
            System.out.println("order a food");
        });
        Thread t2 = new Thread(() -> {
            System.out.println("confirm by rest...");
        });
        Thread t3 = new Thread(() -> {
            System.out.println("food is served");
        });
        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Food is completed");
    }
}
