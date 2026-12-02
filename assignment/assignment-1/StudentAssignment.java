
import java.util.*;
import java.util.function.*;

// Student class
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

// Main class
public class StudentAssignment {

    public static void main(String[] args) {

        // 1. Store at least 10 students in a collection
        List<Student> students = Arrays.asList(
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

        // 2. Predicate: Filter students who scored 50 or above
        Predicate<Student> passed =
            student -> student.getMarks() >= 50;

        // 3. Function: Convert Student object into display string
        Function<Student, String> display =
            student -> "Student ID: " + student.getStudentId()
                    + ", Name: " + student.getName()
                    + ", Marks: " + student.getMarks();

        // 4. Consumer: Print the display string
        Consumer<String> printer = System.out::println;

        // 5. Execute the complete stream pipeline
        System.out.println("Students who scored 50 or above:");
        System.out.println("--------------------------------");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(printer);
    }
}
