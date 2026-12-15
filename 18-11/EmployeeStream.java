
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

public class EmployeeStream{
    public static void main(String[] args){
        List<Employee> employees =Arrays.asList(
             new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );
        
         employees.stream()
                   .filter(e->e.salary>40000)
                   .forEach(System.out::println);
        

         employees.stream()
           .map(e->e.name.toUpperCase())
           .forEach(System.out::println);

         employees.stream()
                 .sorted(Comparator.comparingDouble((Employee e)->e.salary).reversed())
                  .forEach(System.out::println);

         employees.stream()
               .map(e->e.department)
               .distinct()
                .forEach(System.out::println);


         employees.stream()
           .peek(e-> System.out.println(" processing of name: "+ e.name))
            .forEach(System.out::println);

         double totalsalary = employees.stream()
             .map(e->e.salary)
             .reduce(0.0,(a,b)-> a+b);

             System.out.println(totalsalary);

         boolean result = employees.stream()
         .allMatch(e->e.salary>6000);
        System.out.println(result);


     long count = employees.stream()
     .filter(e->e.salary>40000)
     .count();

     System.out.println(count);


    }
    
    
    }
