import java.util.Scanner;
public class day5 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the number of items to order:");
            int n = sc.nextInt();
        }
        Thread t1 = new Thread(() -> {
            System.out.println("placing order");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("confirm the order");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("order ready to pick");
        });

        t1.start();
        t2.start();
        t3.start();

        System.out.println("ready to eat the food");
    }
}