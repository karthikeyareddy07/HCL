import java.util.concurrent.*;

class Student implements Runnable {

    int tel = 85;
    int hind = 90;
    int english = 95;

    public void run() {

        int total = tel + hind + english;

        System.out.println("Using ExecutorService");
        System.out.println("Subject 1: " + tel);
        System.out.println("Subject 2: " + hind);
        System.out.println("Subject 3: " + english);
        System.out.println("Total Marks: " + total);
    }
}

public class day6 {

    public static void main(String[] args) {

        Student s = new Student();

        ExecutorService ex = Executors.newSingleThreadExecutor();

        ex.execute(s);

        ex.shutdown();
    }
}