import java.util.concurrent.*;

public class StudentMarksSimple {
    public static void main(String[] args) throws Exception {
        int m1 = 80, m2 = 85, m3 = 90;

        // Runnable: runs an action, returns nothing (void)
        Runnable printTotal = () -> {
            int total = m1 + m2 + m3;
            System.out.println("Total Marks: " + total + "/300");
        };

        // Callable: computes and returns a value (percentage)
        Callable<Double> getPercentage = () -> {
            int total = m1 + m2 + m3;
            return (total / 300.0) * 100;
        };

        ExecutorService pool = Executors.newSingleThreadExecutor();
        pool.submit(printTotal).get(); // wait for total to print
        double percentage = pool.submit(getPercentage).get(); // get percentage

        System.out.println("Percentage: " + percentage + "%");
        pool.shutdown();
    }
}