
package vvce.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(10, 5 + 5);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, 10 - 5);
    }
}

