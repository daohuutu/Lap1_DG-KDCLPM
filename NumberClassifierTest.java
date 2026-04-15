import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberClassifierTest {

    @Test
    void testMoreEven() {
        int[] arr = {2, 4, 6, 1};
        assertEquals("More even numbers", NumberClassifier.classifyNumbers(arr));
    }

    @Test
    void testMoreOdd() {
        int[] arr = {1, 3, 5, 2};
        assertEquals("More odd numbers", NumberClassifier.classifyNumbers(arr));
    }

    @Test
    void testEqual() {
        int[] arr = {1, 2};
        assertEquals("Equal even and odd numbers", NumberClassifier.classifyNumbers(arr));
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        assertEquals("Equal even and odd numbers", NumberClassifier.classifyNumbers(arr));
    }
}