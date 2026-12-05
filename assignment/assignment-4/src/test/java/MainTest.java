
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testCalculateAverage() {
        int[] marks = {80, 90, 71, 85, 95};

        double result = Main.calculateAverage(marks);

        assertEquals(84.2, result, 0.001);
    }

    @Test
    void testEmptyMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> Main.calculateAverage(new int[]{}));
    }

    @Test
    void testNullMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> Main.calculateAverage(null));
    }
}
