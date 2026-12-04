
import java.util.List;
import java.util.Set;
import java.util.Map;

public class ModernJavaLab {

    // 1. Sealed interface
    sealed interface Shape permits Circle, Rectangle, Triangle {
    }

    // 2. Records with compact constructor validation
    record Circle(double radius) implements Shape {
        Circle {
            if (radius <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }
        }
    }

    record Rectangle(double length, double width) implements Shape {
        Rectangle {
            if (length <= 0 || width <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive");
            }
        }
    }

    record Triangle(double base, double height) implements Shape {
        Triangle {
            if (base <= 0 || height <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive");
            }
        }
    }

    // 3. Pattern matching with switch (Java 17 preview)
    static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.length() * r.width();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    // 4. Text block for invoice email
    static void displayInvoiceEmail() {
        String invoiceEmail = """
                Subject: Invoice Generated

                Dear Customer,

                Your invoice has been generated successfully.

                Invoice Number: INV-2026-001
                Amount: Rs. 2500
                Status: Paid

                Thank you for your business!
                """;

        System.out.println(invoiceEmail);
    }

    // 5. Immutable collections
    static void demonstrateImmutableCollections() {
        System.out.println("\n===== IMMUTABLE COLLECTIONS =====");

        List<String> names = List.of("Alice", "Bob", "Charlie");
        Set<Integer> numbers = Set.of(10, 20, 30);
        Map<Integer, String> students = Map.of(
                1, "Alice",
                2, "Bob",
                3, "Charlie"
        );

        System.out.println("List: " + names);
        System.out.println("Set: " + numbers);
        System.out.println("Map: " + students);

        try {
            names.add("David");
        } catch (UnsupportedOperationException e) {
            System.out.println("Modification failed: " + e);
        }
    }

    // 6. Modern String methods
    static void demonstrateStringMethods() {
        System.out.println("\n===== MODERN STRING METHODS =====");

        String input = "   Hello Java 21   ";
        String blankInput = "   ";

        System.out.println("Original: [" + input + "]");
        System.out.println("After strip(): [" + input.strip() + "]");
        System.out.println("Is blank? " + blankInput.isBlank());

        String message = """
                Welcome to Java
                Learn modern features
                Practice every day
                """;

        System.out.println("Lines:");
        message.lines().forEach(System.out::println);

        System.out.println("Repeat: " + "Java! ".repeat(3));
    }

    // 7. var - local variable type inference
    static void demonstrateVar() {
        System.out.println("\n===== VAR KEYWORD =====");

        var language = "Java";
        var version = 17;
        var price = 2500.50;

        System.out.println("Language: " + language);
        System.out.println("Version: " + version);
        System.out.println("Price: Rs." + price);
    }

    // 8. Record validation demonstration
    static void demonstrateRecordValidation() {
        System.out.println("\n===== RECORD VALIDATION =====");

        try {
            Circle invalidCircle = new Circle(-5);
            System.out.println(invalidCircle);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        System.out.println("===== SHAPE & INVOICE LAB =====");

        System.out.println("\n===== SHAPE AREAS =====");

        List<Shape> shapes = List.of(
                new Circle(5),
                new Rectangle(10, 4),
                new Triangle(6, 8)
        );

        for (Shape shape : shapes) {
            System.out.printf(
                    "%s area: %.2f%n",
                    shape.getClass().getSimpleName(),
                    calculateArea(shape)
            );
        }

        displayInvoiceEmail();

        demonstrateImmutableCollections();

        demonstrateStringMethods();

        demonstrateVar();

        demonstrateRecordValidation();

        System.out.println("\n===== EXECUTION COMPLETED =====");
    }
}
