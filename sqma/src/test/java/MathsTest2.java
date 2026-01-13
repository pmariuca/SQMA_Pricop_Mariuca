import static org.junit.Assert.*;
import org.junit.Test;

public class MathsTest2 {
    @Test
    public void testDivide() {
        Maths m = new Maths();
        assertEquals(2.0, m.divide(4, 2), 0.001);
    }

    @Test
    public void testCountEvenNumbers() {
        Maths m = new Maths();
        int[] values = {1, 2, 4, 7, 8};
        assertEquals(3, m.countEvenNumbers(values));
    }
}
