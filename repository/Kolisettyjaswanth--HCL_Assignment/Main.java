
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

public class Main{
    public static void main(String[] args){
        List<Employee> employees =Arrays.asList(
             new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );
        //filter
        employees.stream().filter(e -> e.salary <= 5000).forEach(System.out::println);
        //map
        employees.stream().map(e -> e.name).forEach(System.out::println);
        //limit
        employees.stream().filter(e -> e.salary <= 20000).limit(1).forEach(System.out::println);
        //takewhile
        employees.stream().map(e -> e.name).forEach(System.out::println);
    }
}