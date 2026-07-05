package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class NegativeLongTest {
    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @Test
    @DisplayName("isNegative: evalúa < 0")
    void testIsNegative() {
        assertTrue(calculator.isNegative(-10L));
        assertFalse(calculator.isNegative(0L));
        assertFalse(calculator.isNegative(5L));
    }
}
