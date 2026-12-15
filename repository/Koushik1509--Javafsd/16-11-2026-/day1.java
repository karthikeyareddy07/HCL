import java.util.*;
import java.util.function.*;

@FunctionalInterface
interface Demo {
    void display();
}

public class day1 {
    public static void main(String[] args) {

        // 1. Employee Attendance List
        List<Integer> attendance =
            Arrays.asList(95, 45, 80, 30, 100);

        
        Predicate<Integer> p = a -> a >= 75;

        // 3. Consumer - Print attendance
        Consumer<Integer> c = a -> System.out.println(a);

        System.out.println("Eligible Attendance:");

        // 4. forEach() with filter
        attendance.stream()
                  .filter(p)
                  .forEach(c);

        // 5. Functional Interface
        Demo d = () -> System.out.println("Hello Java");
        d.display();

        // 6. Consumer Interface
        Consumer<String> con =
            a -> System.out.println(a);
        con.accept("Consumer Example");

        // 7. Supplier Interface
        Supplier<String> s =
            () -> "Welcome to Java";
        System.out.println(s.get());

        // 8. Predicate Interface
        Predicate<Integer> check =
            a -> a > 50;
        System.out.println(check.test(60));

        // 9. Lambda Expression
        Demo obj =
            () -> System.out.println("Lambda Expression");
        obj.display();
    }
}