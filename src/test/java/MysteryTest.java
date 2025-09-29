import junit.framework.TestCase;

public class MysteryTest extends TestCase {
    Mystery value = new Mystery();

    public void testForMysteryFirstRow() {
        int result = value.print(1);
        assertEquals(0, result);
    }
}