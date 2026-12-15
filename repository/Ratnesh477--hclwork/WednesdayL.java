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

public class WednesdayL {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        
        boolean result1 = employees.stream()
            .noneMatch(e -> e.salary > 100000);

        System.out.println("None Match: " + result1);


        
        boolean result2 = employees.stream()
            .anyMatch(e -> e.department.equals("IT"));

        System.out.println("Any Match: " + result2);


       
        Optional<Employee> result3 = employees.stream()
            .filter(e -> e.salary > 40000)
            .findFirst();

        result3.ifPresent(System.out::println);


       
        Optional<Employee> result4 = employees.stream()
            .filter(e -> e.department.equals("HR"))
            .findAny();

        result4.ifPresent(System.out::println);


        
        Map<String, List<Employee>> result5 = employees.stream()
            .collect(Collectors.groupingBy(e -> e.department));

        System.out.println("Grouping By: " + result5);


        
        Map<Boolean, List<Employee>> result6 = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.salary >= 50000));

        System.out.println("Partitioning By: " + result6);


        
        Employee[] result7 = employees.stream()
            .toArray(Employee[]::new);

        System.out.println("Array Elements:");

        for (Employee e : result7) {
            System.out.println(e);
        }
    }
}
