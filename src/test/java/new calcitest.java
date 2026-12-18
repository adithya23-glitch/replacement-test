
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NewCalciTest {

    NewCalci calc = new NewCalci();

    @Test
    void testAddition() {
        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calc.subtract(10, 5));
    }
}
