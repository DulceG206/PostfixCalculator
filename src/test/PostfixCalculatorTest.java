import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PostfixCalculatorTest {

    @Test
    public void testSimpleExpression() {
        IStack<Integer> stack = new VectorStack<>();
        PostfixCalculator calc = new PostfixCalculator(stack);
        assertEquals(15, calc.evaluate("1 2 + 4 * 3 +"));
    }

    @Test
    public void testAnotherExpression() {
        IStack<Integer> stack = new VectorStack<>();
        PostfixCalculator calc = new PostfixCalculator(stack);
        assertEquals(30, calc.evaluate("6 2 3 + *"));
    }

    @Test
    public void testDivisionByZero() {
        IStack<Integer> stack = new VectorStack<>();
        PostfixCalculator calc = new PostfixCalculator(stack);
        assertThrows(ArithmeticException.class, () -> {
            calc.evaluate("4 0 /");
        });
    }
}
