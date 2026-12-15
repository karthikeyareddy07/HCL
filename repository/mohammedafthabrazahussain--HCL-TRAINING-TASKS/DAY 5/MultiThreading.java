
public class main {
    public static void main(String[] args) throws Exception {

        Thread t1 = new Thread(() -> {
            System.out.println("Task 1 is running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Task 2 is running");
        });

        Thread t3 = new Thread(() -> {
            System.out.println("Task 3 is running");
        });

        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());
        System.out.println("Thread 3 Priority: " + t3.getPriority());

        t1.setPriority(4);
        t2.setPriority(8);
        t3.setPriority(6);

        t1.start();
        t2.start();
        t3.start();
    }
}
