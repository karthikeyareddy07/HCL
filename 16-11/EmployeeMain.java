import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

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
        return "ID: " + id
                + ", Name: " + name
                + ", Department: " + department
                + ", Salary: " + salary;
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Ravi", "IT", 50000),
                new Employee(2, "Raj", "HR", 30000),
                new Employee(3, "Kiran", "IT", 70000),
                new Employee(4, "Arjun", "Finance", 45000),
                new Employee(5, "Sai", "HR", 60000)
        );

        System.out.println("Employees earning more than 40000:");
        employees.stream()
                .filter(employee -> employee.salary > 40000)
                .forEach(System.out::println);

        System.out.println("\nEmployee names in uppercase:");
        employees.stream()
                .map(employee -> employee.name.toUpperCase(Locale.ROOT))
                .forEach(System.out::println);

        System.out.println("\nEmployees sorted by salary:");
        employees.stream()
                .sorted(Comparator.comparingDouble((Employee employee) -> employee.salary).reversed())
                .forEach(System.out::println);

        System.out.println("\nDistinct departments:");
        employees.stream()
                .map(employee -> employee.department)
                .distinct()
                .forEach(System.out::println);

        System.out.println("\nEmployee processing:");
        employees.stream()
                .peek(employee -> System.out.println("Processing name: " + employee.name))
                .forEach(System.out::println);

        double totalSalary = employees.stream()
                .map(employee -> employee.salary)
                .reduce(0.0, (first, second) -> first + second);
        System.out.println("\nTotal salary: " + totalSalary);

        boolean allSalariesGreaterThan6000 = employees.stream()
                .allMatch(employee -> employee.salary > 6000);
        System.out.println("All salaries greater than 6000: " + allSalariesGreaterThan6000);

        long count = employees.stream()
                .filter(employee -> employee.salary > 40000)
                .count();
        System.out.println("Employees earning more than 40000: " + count);
    }
}
