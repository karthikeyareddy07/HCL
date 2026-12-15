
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
        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class Intermediate {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        // 1. flatMap()
        employees.stream()
            .flatMap(e -> Arrays.stream(e.name.split("")))
            .forEach(System.out::println);

        // 2. limit()
        employees.stream()
            .limit(3)
            .forEach(System.out::println);

        // 3. dropWhile()
        employees.stream()
            .dropWhile(e -> e.id <= 2)
            .forEach(System.out::println);

        // 4. takeWhile()
        employees.stream()
            .takeWhile(e -> e.id <= 3)
            .forEach(System.out::println);
    }
}

