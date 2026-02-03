import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTests {

    @Test
    void testDivideSuccess() {
        Calculator calculator = new Calculator();
        assertEquals (7,calculator.divide(42,6));
    }
    @Test
    void testDivideFail() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }


}
