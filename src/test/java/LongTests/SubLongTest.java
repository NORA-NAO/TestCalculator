package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubLongTest {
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
    @DisplayName("Resta de longs")
    void testSubLong() {
        assertEquals(4L, calculator.sub(7L, 3L));
        assertEquals(1L, calculator.sub(-2L, -3L));
        assertEquals(8L, calculator.sub(4L, -4L));
        assertEquals(-8L, calculator.sub(-4L, 4L));
    }

    @Test
    @DisplayName("Desbordamiento inferior")
    void testSubLongUnderflow() {
        long min = Long.MIN_VALUE;

        long expectedResult = Long.MAX_VALUE;
        assertEquals(expectedResult, calculator.sub(min, 1),
                "Restar 1 al MIN_VALUE debe producir un comportamiento de underflow (Long.MAX_VALUE)");
    }

    @Test
    @DisplayName("Desbordamiento superior")
    void testSubLongOverflow() {
        long max = Long.MAX_VALUE;

        long expectedResult = Long.MIN_VALUE;
        assertEquals(expectedResult, calculator.sub(max, -1),
                "Restar -1 al MAX_VALUE debe producir un overflow hacia Long.MIN_VALUE");
    }
}
