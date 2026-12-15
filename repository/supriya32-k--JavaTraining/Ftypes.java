
import java.util.*;
import java.util.function.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class Ftypes {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", 50000),
            new Employee(2, "Raj", 30000),
            new Employee(3, "Kiran", 70000),
            new Employee(4, "Arjun", 45000),
            new Employee(5, "Sai", 60000)
        );

        // 1. Consumer Interface
        Consumer<Employee> c = e ->
            System.out.println(e.id + " " + e.name + " " + e.salary);

        System.out.println("Employee Details:");
        employees.forEach(c);


        // 2. Supplier Interface
        Supplier<String> s = () -> "New Employee: Rahul";

        System.out.println("\nSupplier:");
        System.out.println(s.get());


        // 3. Predicate Interface
        Predicate<Employee> p = e -> e.salary > 40000;

        System.out.println("\nEmployees with salary > 40000:");

        employees.stream()
            .filter(p)
            .forEach(e -> System.out.println(e.name));
    }
}
