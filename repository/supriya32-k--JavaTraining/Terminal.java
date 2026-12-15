
import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}

public class Terminal {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        System.out.println("1. forEach:");
        employees.stream()
            .forEach(System.out::println);

        System.out.println("\n2. collect:");
        List<String> names = employees.stream()
            .map(e -> e.name)
            .collect(Collectors.toList());
        System.out.println(names);

        System.out.println("\n3. count:");
        long count = employees.stream().count();
        System.out.println(count);

        System.out.println("\n4. min:");
        Optional<Employee> min = employees.stream()
            .min(Comparator.comparingDouble(e -> e.salary));
        min.ifPresent(System.out::println);

        System.out.println("\n5. max:");
        Optional<Employee> max = employees.stream()
            .max(Comparator.comparingDouble(e -> e.salary));
        max.ifPresent(System.out::println);

        System.out.println("\n6. reduce:");
        double totalSalary = employees.stream()
            .map(e -> e.salary)
            .reduce(0.0, Double::sum);
        System.out.println(totalSalary);

        System.out.println("\n7. allMatch:");
        boolean all = employees.stream()
            .allMatch(e -> e.salary >= 30000);
        System.out.println(all);

        System.out.println("\n8. anyMatch:");
        boolean any = employees.stream()
            .anyMatch(e -> e.department.equals("IT"));
        System.out.println(any);

        System.out.println("\n9. findFirst:");
        Optional<Employee> first = employees.stream()
            .filter(e -> e.department.equals("HR"))
            .findFirst();
        first.ifPresent(System.out::println);

        System.out.println("\n10. findAny:");
        Optional<Employee> anyEmployee = employees.stream()
            .filter(e -> e.department.equals("IT"))
            .findAny();
        anyEmployee.ifPresent(System.out::println);
    }
}
 