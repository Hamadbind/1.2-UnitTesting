import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

public class CollatzTest {

    @Test
    void testSequenceFor6() {
        List<Integer> expected = Arrays.asList(6, 3, 10, 5, 16, 8, 4, 2, 1);
        assertEquals(expected, Collatz.sequence(6));
    }

    @Test
    void testSequenceFor1() {
        List<Integer> expected = Arrays.asList(1);
        assertEquals(expected, Collatz.sequence(1));
    }

    @Test
    void testInvalidInput() {
        assertTrue(Collatz.sequence(0).isEmpty());
        assertTrue(Collatz.sequence(-5).isEmpty());
    }
}
