package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Pruebas de la clase Calculator")
public class SumLongTest {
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
    @DisplayName("Suma de longs: casos positivos, negativos y cero")
    public void testSumLong() {
        assertEquals(10L, calculator.sum(7L, 3L));
        assertEquals(-5L, calculator.sum(-2L, -3L));
        assertEquals(0, calculator.sum(5L, -5L));
    }

    @Test
    @DisplayName("Desbordamiento superior")
    public void testSumLongOverflow() {
        long max = Long.MAX_VALUE;
        long overflowValue = 1L;
        long result = calculator.sum(max, overflowValue);
        assertEquals(Long.MIN_VALUE, result,
                "La suma de Long.MAX_VALUE + 1 debería desbordar a Long.MIN_VALUE");
    }

    @Test
    @DisplayName("Desbordamiento inferior")
    public void testSumLongUnderflow() {
        long min = Long.MIN_VALUE;
        long resultadoEsperado = Long.MAX_VALUE;
        assertEquals(resultadoEsperado, calculator.sum(min, -1L),
                "La suma 1 al MIN_VALUE debe producir un comportamiento de underflow (Long.MAX_VALUE)");
    }
}
