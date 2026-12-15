import java.util.List;
import java.util.Arrays;

public class StreamVsParallelStreamDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80);
        System.out.println("Sequential:");
        numbers.stream().forEach(number -> System.out.println(Thread.currentThread().getName() + " :" + number));
        System.out.println("Parallel:");
        numbers.parallelStream()
                .forEach(number -> System.out.println(Thread.currentThread().getName() + " :" + number));
    }
}
