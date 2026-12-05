
public class Main {

    public static double calculateAverage(int[] marks) {
        if (marks == null || marks.length == 0) {
            throw new IllegalArgumentException("Marks cannot be empty");
        }

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        // Corrected: convert total to double before division
        return (double) total / marks.length;
    }

    public static void main(String[] args) {
        int[] marks = {80, 90, 71, 85, 95};

        double average = calculateAverage(marks);

        System.out.println("Student Marks Calculator");
        System.out.println("Average Marks: " + average);
    }
}
