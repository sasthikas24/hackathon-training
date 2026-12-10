
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {

        // 1. Create an immutable collection of 10 students
        List<Student> students = List.of(
            new Student(101, "Arun", "CSE", 4, 85, 90, 88),
            new Student(102, "Priya", "ECE", 4, 78, 82, 80),
            new Student(103, "Rahul", "CSE", 3, 65, 70, 68),
            new Student(104, "Sneha", "IT", 5, 92, 95, 94),
            new Student(105, "Karthik", "ECE", 3, 72, 75, 70),
            new Student(106, "Divya", "IT", 4, 88, 91, 86),
            new Student(107, "Vikram", "MECH", 5, 60, 65, 62),
            new Student(108, "Anjali", "CSE", 4, 95, 93, 97),
            new Student(109, "Rohit", "MECH", 3, 80, 78, 82),
            new Student(110, "Meena", "ECE", 5, 55, 60, 58)
        );

        System.out.println("STUDENT PERFORMANCE ANALYTICS SYSTEM");
        System.out.println("=====================================");
        System.out.println("Total Students: " + students.size());

        // 2. Display all student records
        System.out.println("\n1. ALL STUDENT RECORDS");
        System.out.println("======================");

        students.forEach(System.out::println);

        // 3. Filter students scoring above 75%
        Predicate<Student> above75Predicate =
                student -> student.getPercentage() > 75;

        List<Student> above75Students = students.stream()
                .filter(above75Predicate)
                .collect(Collectors.toList());

        System.out.println("\n2. STUDENTS SCORING ABOVE 75%");
        System.out.println("=============================");

        above75Students.forEach(System.out::println);

        System.out.println("Total students above 75%: "
                + above75Students.size());

        // 4. Calculate average percentage
        double averagePercentage = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.println("\n3. AVERAGE STUDENT PERCENTAGE");
        System.out.println("=============================");

        System.out.printf("Average Percentage: %.2f%%%n",
                averagePercentage);

        // 5. Find student with highest total marks
        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(
                        Student::getTotalMarks));

        System.out.println("\n4. HIGHEST MARKS STUDENT");
        System.out.println("========================");

        topper.ifPresent(System.out::println);

        // 6. Group students by department
        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment));

        System.out.println("\n5. DEPARTMENT-WISE STUDENT GROUPING");
        System.out.println("===================================");

        departmentGroups.forEach((department, studentList) -> {
            System.out.println("\nDepartment: " + department);
            studentList.forEach(System.out::println);
        });

        // 7. Sort students by total marks in descending order
        List<Student> sortedStudents = students.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getTotalMarks).reversed())
                .collect(Collectors.toList());

        System.out.println("\n6. STUDENTS SORTED BY TOTAL MARKS");
        System.out.println("================================");

        sortedStudents.forEach(System.out::println);

        // 8. Find top three students
        List<Student> topThreeStudents = sortedStudents.stream()
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("\n7. TOP THREE STUDENTS");
        System.out.println("=====================");

        topThreeStudents.forEach(System.out::println);

        // 9. Search for unavailable student using Optional
        int searchStudentId = 999;

        Optional<Student> searchedStudent = students.stream()
                .filter(student ->
                        student.getStudentId() == searchStudentId)
                .findFirst();

        System.out.println("\n8. OPTIONAL STUDENT SEARCH");
        System.out.println("==========================");

        searchedStudent.ifPresentOrElse(
                System.out::println,
                () -> System.out.println(
                        "Student with ID " + searchStudentId
                                + " was not found.")
        );

        // 10. Generate department-wise performance report
        System.out.println("\n9. DEPARTMENT-WISE PERFORMANCE REPORT");
        System.out.println("=====================================");

        // Generate report asynchronously
        CompletableFuture<String> reportFuture =
                CompletableFuture.supplyAsync(
                        () -> generateDepartmentReport(departmentGroups));

        String departmentReport = reportFuture.join();

        System.out.println(departmentReport);

        System.out.println("\nASYNC REPORT GENERATION COMPLETED");
        System.out.println("=================================");
    }

    // Method to generate department-wise performance report
    private static String generateDepartmentReport(
            Map<String, List<Student>> departmentGroups) {

        StringBuilder report = new StringBuilder();

        report.append("Department Performance Summary\n");
        report.append("-------------------------------\n");

        departmentGroups.forEach((department, studentList) -> {

            double departmentAverage = studentList.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0.0);

            double highestMarks = studentList.stream()
                    .mapToDouble(Student::getTotalMarks)
                    .max()
                    .orElse(0.0);

            report.append("\nDepartment: ")
                    .append(department)
                    .append("\n");

            report.append("Number of Students: ")
                    .append(studentList.size())
                    .append("\n");

            report.append("Average Percentage: ")
                    .append(String.format("%.2f%%",
                            departmentAverage))
                    .append("\n");

            report.append("Highest Total Marks: ")
                    .append(highestMarks)
                    .append("\n");
        });

        return report.toString();
    }
}
