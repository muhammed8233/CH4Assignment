import junit.framework.TestCase;

public class DisplayNumberTest extends TestCase {
    DisplayNumber number = new DisplayNumber();

    public void testNumberToDisplayForN2(){
        int result = number.setNumbers(2);
        assertEquals(2, result);
    }
    public void testNumberToDisplayForN3(){
        int result = number.setNumbers(3);
        assertEquals(3, result);
    }
    public void testNumberToDisplayForN4(){
        int result = number.setNumbers(4);
        assertEquals(4, result);
    }

}