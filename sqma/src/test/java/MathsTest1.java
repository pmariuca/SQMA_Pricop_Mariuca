import static org.junit.Assert.*;
import org.junit.Test;

public class MathsTest1 {
    @Test
    public void testSum() {
        Maths m = new Maths();
        assertEquals(5, m.sum(2, 3));
    }

    @Test
    public void testIsEven() {
        Maths m = new Maths();
        assertTrue(m.isEven(4));
        assertFalse(m.isEven(5));
    }
}
