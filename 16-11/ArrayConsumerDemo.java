import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ArrayConsumerDemo {
    public static void main(String[] args) {
        List<Integer> salaries = Arrays.asList(32000, 47000, 58000, 39000, 72000);
        Consumer<Integer> printEligibleSalary = salary -> {
            if (salary >= 45000) {
                System.out.println("Eligible salary: " + salary);
            }
        };

        salaries.forEach(printEligibleSalary);
    }
}
