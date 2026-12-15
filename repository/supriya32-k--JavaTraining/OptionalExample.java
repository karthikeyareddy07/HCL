
import java.util.*;
import java.util.function.Supplier;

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

public class OptionalExample {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        Optional<Employee> emp = employees.stream()
            .filter(e -> e.id == 1)
            .findFirst();

        Optional<Employee> missing = employees.stream()
            .filter(e -> e.id == 10)
            .findFirst();

        Optional<Employee> a = Optional.of(employees.get(0));
        Optional<Employee> b = Optional.ofNullable(null);
        Optional<Employee> c = Optional.empty();

        System.out.println("of: " + a);
        System.out.println("ofNullable: " + b);
        System.out.println("empty: " + c);

        System.out.println("isPresent: " + emp.isPresent());
        System.out.println("isEmpty: " + missing.isEmpty());
        System.out.println("get: " + emp.get());

        emp.ifPresent(e -> System.out.println("Employee: " + e.name));

        missing.ifPresentOrElse(
            e -> System.out.println(e.name),
            () -> System.out.println("Employee not found")
        );

        Employee defaultEmp = new Employee(0, "Unknown", "NA", 0);

        System.out.println("orElse: " + missing.orElse(defaultEmp));

        System.out.println("orElseGet: " +
            missing.orElseGet(() -> defaultEmp));

        try {
            missing.orElseThrow(
                () -> new NoSuchElementException("Employee not found")
            );
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }

        Optional<String> name = emp.map(e -> e.name);
        System.out.println("map: " + name);

        Optional<String> dept = emp.flatMap(
            e -> Optional.ofNullable(e.department)
        );
        System.out.println("flatMap: " + dept);

        Optional<Employee> highSalary = emp.filter(
            e -> e.salary > 40000
        );
        System.out.println("filter: " + highSalary);

        Optional<Employee> result = missing.or(() -> emp);
        System.out.println("or: " + result);

        long count = emp.stream().count();
        System.out.println("stream count: " + count);
    }
}
