package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MultDoubleTest {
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
    @DisplayName("Multiplicación de doubles")
    void testMultLong() {
        assertEquals(5d, calculator.mult(2.5, 2.0));
        assertEquals(-3d, calculator.mult(-1.2, 2.0));
        assertEquals(0d, calculator.mult(0d, -10.5));
        assertEquals(0d, calculator.mult(0.1, 0.2));
    }

    @Test
    void testValoresExtremosEInfinitos() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.mult(Double.POSITIVE_INFINITY, 2.0));
        assertEquals(Double.NEGATIVE_INFINITY, calculator.mult(Double.POSITIVE_INFINITY, -2.0));
    }

    @Test
    void testMultiplicacionIndeterminada_NaN() {
        double resultado = calculator.mult(0.0, Double.POSITIVE_INFINITY);
        assertTrue(Double.isNaN(resultado), "Multiplicar cero por infinito debe resultar en NaN");
    }
}
