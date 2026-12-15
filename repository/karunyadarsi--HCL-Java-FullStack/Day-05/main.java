
// public class main {
//     public static void main(String[] args) {
//         System.out.println("Task1");
//         Thread t =Thread.currentThread(); //1000=1second
//         System.out.println(t.getName());
//         System.out.println("Task2");
//         //get priority 1-10,max priority=10, min priority=1, normal priority=5
//         System.out.println("Task3");
//     }
// }

public class main {
    public static void Main(String[] args) throws Exception {
        Thread t1=new Thread(()->{
            System.out.println("Thread 1 is running");
        });

        Thread t2=new Thread(()->{
            System.out.println("Thread 2 is running");
        });

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        t2.setPriority(8); //priority number does not effect the execution flow
        t1.start();
        t2.start();
    }
}