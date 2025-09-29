import junit.framework.TestCase;

public class DanglingElseProblem2Test extends TestCase {
    DanglingElseProblem2 prob = new DanglingElseProblem2();

    public void testPrintA() {
        int result = prob.printA();
        assertEquals(9, result);
    }

    public void testDisplay() {
        int result = prob.printB();
        assertEquals(9, result);

    }
}