
import java.util.*;
import java.util.function.*;

class Student {

    private int studentId;
    private String name;
    private double marks;

    public Student(int studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }
}

public class StudentManagementReport {

    public static void main(String[] args) {

        // 1. Store student details in a collection
        List<Student> students = List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 45),
            new Student(103, "Kavin", 72),
            new Student(104, "Divya", 38),
            new Student(105, "Rahul", 90),
            new Student(106, "Sneha", 55),
            new Student(107, "Vijay", 30),
            new Student(108, "Meena", 68),
            new Student(109, "Ajay", 49),
            new Student(110, "Karthik", 78)
        );

        // 2. Predicate: Check whether student passed
        Predicate<Student> passedStudent =
            student -> student.getMarks() >= 50;

        // 3. Stream: Count passed students
        long passedCount = students.stream()
                .filter(passedStudent)
                .count();

        // 4. Stream: Calculate highest and average marks
        DoubleSummaryStatistics markStats = students.stream()
                .mapToDouble(Student::getMarks)
                .summaryStatistics();

        // 5. Optional: Find the student with highest marks
        Optional<Student> highestStudent = students.stream()
                .max(Comparator.comparingDouble(Student::getMarks));

        // 6. Function: Map marks to grades using switch expression
        Function<Student, String> gradeFunction = student -> {
            int markRange = (int) student.getMarks() / 10;

            return switch (markRange) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                case 5 -> "E";
                default -> "F";
            };
        };

        // 7. Function: Convert student into display string
        Function<Student, String> displayStudent =
            student -> "Student ID: " + student.getStudentId()
                    + " | Name: " + student.getName()
                    + " | Marks: " + student.getMarks()
                    + " | Grade: " + gradeFunction.apply(student);

        // 8. Consumer: Print the result
        Consumer<String> printer = System.out::println;

        // 9. Create report using Java Text Block
        String report = """
                =================================
                    STUDENT PERFORMANCE REPORT
                =================================
                Total Students : %d
                Passed Students: %d
                Highest Mark   : %.1f (%s)
                Average Mark   : %.1f
                """.formatted(
                    students.size(),
                    passedCount,
                    markStats.getMax(),
                    highestStudent.map(Student::getName).orElse("N/A"),
                    markStats.getAverage()
                );

        printer.accept(report);

        // 10. Display passed students
        printer.accept("PASSED STUDENTS");
        printer.accept("----------------");

        students.stream()
                .filter(passedStudent)
                .map(displayStudent)
                .forEach(printer);

        // 11. Optional: Search student by ID
        int searchId = 105;

        Optional<Student> searchResult = students.stream()
                .filter(student -> student.getStudentId() == searchId)
                .findFirst();

        printer.accept("\nSTUDENT SEARCH RESULT");
        printer.accept("---------------------");

        searchResult
                .map(displayStudent)
                .ifPresentOrElse(
                    result -> printer.accept("Found: " + result),
                    () -> printer.accept(
                        "No student found with ID: " + searchId
                    )
                );
    }
}
