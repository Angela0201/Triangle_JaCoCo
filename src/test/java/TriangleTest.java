import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangleTest {

    @Test
    public void testEquilateral() {
        assertEquals("Equilateral", Triangle.classify(5, 5, 5));
    }

    @Test
    public void testIsosceles() {
        assertEquals("Isosceles", Triangle.classify(5, 5, 3));
    }

    @Test
    public void testScalene() {
        assertEquals("Scalene", Triangle.classify(4, 5, 6));
    }

    @Test
    public void testNotTriangle() {
        assertEquals("NotATriangle", Triangle.classify(1, 2, 3));
    }

    @Test
    public void testAOutLow() {
        assertEquals("Value of a is not in the range of permitted values", Triangle.classify(0, 5, 5));
    }

    @Test
    public void testAOutHigh() {
        assertEquals("Value of a is not in the range of permitted values", Triangle.classify(201, 5, 5));
    }

    @Test
    public void testBOutLow() {
        assertEquals("Value of b is not in the range of permitted values", Triangle.classify(5, 0, 5));
    }

    @Test
    public void testCOutHigh() {
        assertEquals("Value of c is not in the range of permitted values", Triangle.classify(5, 5, 201));
    }

    @Test
    public void testMinBoundary() {
        assertEquals("Equilateral", Triangle.classify(1, 1, 1));
    }

    @Test
    public void testMaxBoundary() {
        assertEquals("Equilateral", Triangle.classify(200, 200, 200));
    }
}
