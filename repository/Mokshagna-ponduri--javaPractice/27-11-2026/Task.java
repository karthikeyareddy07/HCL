import java.util.concurrent.*;

// Employee class
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Salary: " + salary;
    }
}

public class Task {
    public static void main(String[] args) {

        // 1. runAsync() - Executes task without returning a value
        CompletableFuture<Void> saveEmployee =
            CompletableFuture.runAsync(() -> {
                System.out.println("Saving employee details...");
            });

        // 2. supplyAsync() - Creates employee and returns object
        CompletableFuture<Employee> employee =
            CompletableFuture.supplyAsync(() -> {
                System.out.println("Fetching employee...");
                return new Employee(321, "Mokshagna", 50000);
            });

        // 3. thenApply() - Transform employee data
        CompletableFuture<Double> salary =
            employee.thenApply(emp -> {
                System.out.println("Calculating salary...");
                return emp.salary + 5000;
            });

        // 4. thenAccept() - Consume result without returning value
        CompletableFuture<Void> display =
            employee.thenAccept(emp -> {
                System.out.println("Employee: " + emp);
            });

        // 5. thenCompose() - Chain another asynchronous task
        CompletableFuture<String> department =
            employee.thenCompose(emp ->
                CompletableFuture.supplyAsync(() -> {
                    return "Employee " + emp.name +
                           " belongs to IT department";
                })
            );

        // 6. thenCombine() - Combine two independent results
        CompletableFuture<Double> bonus =
            CompletableFuture.supplyAsync(() -> {
                return 10000.0;
            });

        CompletableFuture<Double> totalSalary =
            salary.thenCombine(bonus, (s, b) -> {
                return s + b;
            });

        // 7. exceptionally() - Handle exceptions
        CompletableFuture<Double> finalSalary =
            totalSalary.exceptionally(ex -> {
                System.out.println("Error: " + ex.getMessage());
                return 0.0;
            });

        // 8. thenRun() - Execute after previous task completes
        CompletableFuture<Void> completed =
            finalSalary.thenRun(() -> {
                System.out.println("Employee processing completed!");
            });

        // Get results and wait for tasks
        System.out.println("Updated Salary: " + finalSalary.join());
        System.out.println(department.join());

        saveEmployee.join();
        display.join();
        completed.join();
    }
}