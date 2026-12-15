
import java.util.*;
class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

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

public class Streams{
    public static void main(String[] args){
        List<Employee> employees =Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        //INTERMEDIATE OPERATIONS

        // employees.stream()
        //     .filter(e->e.salary>50000)
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .map(e->e.name)
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .sorted(Comparator.comparingDouble(e -> e.salary))
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .map(e -> e.department)
        //     .distinct()
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .skip(2)
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .limit(3)
        //     .forEach(System.out::println);
        // System.out.println("");
        //  employees.stream()
        //     .filter(e -> e.salary >= 50000)
        //     .peek(e -> System.out.println("Filtered match: " + e.name))
        //     .map(e -> e.name.toUpperCase())
        //     .forEach(name -> System.out.println("Final output: " + name));
        // System.out.println("");
        // System.out.println("");
        // List<Employee> newHires = Arrays.asList(
        //     new Employee(6, "Anita", "Finance", 55000),
        //     new Employee(7, "Vikram", "IT", 65000)
        // );
        // List<List<Employee>> allGroups = Arrays.asList(employees, newHires);

        // allGroups.stream()
        //     .flatMap(list -> list.stream())
        //     .forEach(System.out::println);
        // System.out.println("");
        // System.out.println("");
        // employees.stream()
        //     .takeWhile(e -> e.salary < 50000)
        //     .forEach(System.out::println);
        // System.out.println("");
        // employees.stream()
        //     .dropWhile(e -> e.salary < 50000)
        //     .forEach(System.out::println);
        // System.out.println("");

        //TERMINAL OPERATIONS
        

         
    }
}