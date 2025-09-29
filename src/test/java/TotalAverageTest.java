import junit.framework.TestCase;

public class TotalAverageTest extends TestCase {
    TotalAverage number = new TotalAverage();

    public void testToCalculateAge() {
        int result = number.calculateAge(50);
        assertEquals(50, result);
    }

    public void testForCalculateAverage() {
        double result = number.calculateAverage(250.0);
        assertEquals(50.0, result);
    }
}