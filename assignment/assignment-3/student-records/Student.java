
public class Student {

    private int studentId;
    private String name;
    private int age;
    private String course;
    private String email;

    public Student(int studentId, String name, int age,
                   String course, String email) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
System.out.println("Student Course: " + course.toUpperCase());
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {
        Student student = new Student(
            101,
            "Rahul",
            21,
            "Computer Science",
            "rahul@gmail.com"
        );

        student.displayDetails();
    }
}
