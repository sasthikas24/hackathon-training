
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeStreamLab {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Arun", "IT", 60000, true),
            new Employee(2, "Priya", "HR", 45000, true),
            new Employee(3, "Rahul", "IT", 75000, true),
            new Employee(4, "Sneha", "Finance", 55000, false),
            new Employee(5, "Karthik", "HR", 50000, true),
            new Employee(6, "Divya", "IT", 90000, true),
            new Employee(7, "Manoj", "Finance", 65000, true),
            new Employee(8, "Anu", "IT", 50000, false),
            new Employee(9, "Ravi", "HR", 70000, true),
            new Employee(10, "Meena", "Finance", 60000, true)
        );

        // Pipeline 1: Filter active employees
        System.out.println("=== Pipeline 1: Active Employees ===");

        employees.stream()
            .filter(Employee::isActive)
            .forEach(System.out::println);

        // Pipeline 2: Calculate average salary by department
        System.out.println("\n=== Pipeline 2: Average Salary by Department ===");

        Map<String, Double> averageSalaryByDepartment =
            employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.averagingDouble(Employee::getSalary)
                ));

        averageSalaryByDepartment.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry ->
                System.out.printf("%-10s Rs. %.2f%n",
                    entry.getKey(), entry.getValue())
            );

        // Pipeline 3: Find top 3 highest-paid employees
        System.out.println("\n=== Pipeline 3: Top 3 Highest-Paid Employees ===");

        employees.stream()
            .sorted(
                Comparator.comparingDouble(Employee::getSalary)
                    .reversed()
                    .thenComparing(Employee::getName)
            )
            .limit(3)
            .forEach(System.out::println);
    }
}
