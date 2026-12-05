
public class StackTraceDemo {

    public static void main(String[] args) {
        String studentName = null;

        // Intentional error for stack trace analysis
        System.out.println(studentName.length());
    }
}
