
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

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        // 1. Print all employees
        employees.stream()
                 .forEach(System.out::println);

        // 2. Employees with salary > 40000
        employees.stream()
                 .filter(e -> e.salary > 40000)
                 .forEach(System.out::println);

        // 3. Print only employee names
        employees.stream()
                 .map(e -> e.name)
                 .forEach(System.out::println);

        // 4. Sort by salary
        employees.stream()
                 .sorted((e1, e2) ->
                     Double.compare(e1.salary, e2.salary))
                 .forEach(System.out::println);

        // 5. Unique departments
        employees.stream()
                 .map(e -> e.department)
                 .distinct()
                 .forEach(System.out::println);

        // 6. Count IT employees
        long count = employees.stream()
                 .filter(e -> e.department.equals("IT"))
                 .count();

        System.out.println("IT Employees: " + count);

        // 7. Highest-paid employee
        Employee highest = employees.stream()
                 .max((e1, e2) ->
                     Double.compare(e1.salary, e2.salary))
                 .orElse(null);

        System.out.println("Highest Salary: " + highest);

        // 8. Total salary
        double total = employees.stream()
                 .map(e -> e.salary)
                 .reduce(0.0, (a, b) -> a + b);

        System.out.println("Total Salary: " + total);

        // 9. Group by department
        Map<String, List<Employee>> grouped =
            employees.stream()
                     .collect(Collectors.groupingBy(e -> e.department));

        System.out.println(grouped);
    }
}
