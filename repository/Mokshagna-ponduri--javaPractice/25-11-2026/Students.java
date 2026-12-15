
import java.util.concurrent.*;
class Student {
    String name;
    int m1,m2,m3;
    Student(String name,int m1,int m2,int m3) {
        this.name=name;
        this.m1=m1;
        this.m2=m2;
        this.m3=m3;
    }
    int getTotal() {
        return m1 + m2 + m3;
    }
    double getPercentage() {
        return (getTotal() / 300.0) * 100;
    }
}

public class Students {
    public static void main(String[] args) throws Exception {
        Student s=new Student("Mokshagna", 85, 90, 95);
        ExecutorService executor=Executors.newSingleThreadExecutor();
        Runnable task1 = () -> {
            System.out.println("Student Name: " + s.name);
            System.out.println("Marks: " + s.m1 + ", " + s.m2 + ", " + s.m3);
        };

        Callable<Integer> task2=() -> {
            System.out.println("Calculating total marks...");
            return s.getTotal();
        };
        executor.submit(task1);
        Future<Integer>result=executor.submit(task2);
        int total=result.get();
        double percentage=(total/300.0)*100;
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        executor.shutdown();
    }
}
