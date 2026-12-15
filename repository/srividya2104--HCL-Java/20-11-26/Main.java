// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Main {
    public static void main(String[] args) {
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

        // Print priorities of t1, t2, and t3
        System.out.println("t1 priority: " + t1.getPriority());
        System.out.println("t2 priority: " + t2.getPriority());
        System.out.println("t3 priority: " + t3.getPriority());
    }
}