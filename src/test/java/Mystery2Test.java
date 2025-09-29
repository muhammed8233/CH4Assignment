import junit.framework.TestCase;

public class Mystery2Test extends TestCase {
    Mystery2 my = new Mystery2();

    public void testForMystery() {
    int result = my.mystery();
    assertEquals(21, result);
    }
}