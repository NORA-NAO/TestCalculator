package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PositiveLongTest {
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
    @DisplayName("isPositive: evalúa > 0")
    void testIsPositive() {
        assertTrue(calculator.isPositive(10L));
        assertFalse(calculator.isPositive(0L));
        assertFalse(calculator.isPositive(-5L));
    }
}
