import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeStream {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(11, "Anika", "Engineering", 72000),
                new Employee(12, "Dev", "Design", 64000),
                new Employee(13, "Mira", "Engineering", 81000),
                new Employee(14, "Rohan", "Support", 52000),
                new Employee(15, "Leena", "Design", 68000));

        Map<String, Long> departmentCounts = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("Employees per department: " + departmentCounts);

        Map<String, Double> averageSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("Average salary by department: " + averageSalaryByDepartment);

        Map<Boolean, List<Employee>> salaryBands = employees.stream()
                .collect(Collectors.partitioningBy(employee -> employee.getSalary() >= 70000));
        System.out.println("At least 70000: " + salaryBands.get(true));
        System.out.println("Below 70000: " + salaryBands.get(false));

        DoubleSummaryStatistics salarySummary = employees.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));
        System.out.println("Salary summary: " + salarySummary);

        Optional<Employee> highestPaid = employees.stream()
                .max((first, second) -> Double.compare(first.getSalary(), second.getSalary()));
        highestPaid.ifPresent(employee -> System.out.println("Highest paid: " + employee));
    }

    private static final class Employee {
        private final int id;
        private final String name;
        private final String department;
        private final double salary;

        private Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        private String getDepartment() {
            return department;
        }

        private double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return "Employee{id=" + id + ", name='" + name
                    + "', department='" + department + "', salary=" + salary + "}";
        }
    }
}
