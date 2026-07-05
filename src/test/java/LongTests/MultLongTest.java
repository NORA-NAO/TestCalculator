package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class MultLongTest {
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
    @DisplayName("Multiplicación de longs")
    void testMultLong() {
        assertEquals(21L, calculator.mult(7L, 3L));
        assertEquals(0L, calculator.mult(5L, 0L));
        assertEquals(-5L, calculator.mult(-1L, 5L));
        assertEquals(5L, calculator.mult(-1L, -5L));
    }

    @Test
    @DisplayName("Desbordamiento Superior")
    void testMultLongOverflow() {
        long max = Long.MAX_VALUE;

        long resultado = calculator.mult(max, 2);
        assertEquals(-2, resultado,
                "La multiplicación desbordada en Java nativo debería ciclar algebraicamente a -2");
    }

    @Test
    @DisplayName("Desbordamiento Inferior")
    void testMultLongUnderflow() {
        long max = Long.MAX_VALUE;

        long resultado = calculator.mult(max, -2);
        assertEquals(2, resultado, "La multiplicación desbordada en Java nativo debería ciclar algebraicamente a 2");
    }
}
