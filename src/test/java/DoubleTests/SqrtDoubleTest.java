package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SqrtDoubleTest {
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
    @DisplayName("Raíz cuadrada")
    void testSqrt() {
        assertEquals(3.0, calculator.sqrt(9.0), 0.0001);
        assertEquals(3.0, calculator.sqrt(-9.0), 0.0001);
    }

    @Test
    @DisplayName("Raíz cuadrada negativa")
    void testSqrtNegative() {
        assertEquals(4.0, calculator.sqrt(-16.0),
                "El método debería convertir el número a positivo y devolver 4.0");
    }

    @Test
    @DisplayName("Raíz con delta")
    void testSqrtDelta() {
        double expectResult = 1.41421356;
        double delta = 0.00000001;

        assertEquals(expectResult, calculator.sqrt(2.0), delta);
        assertEquals(expectResult, calculator.sqrt(-2.0), delta);
    }

    @Test
    @DisplayName("Raíz cuadrada de cero")
    void testSqrtZero() {
        assertEquals(0.0, calculator.sqrt(0.0));
        assertEquals(0.0, calculator.sqrt(-0.0));
    }

    @Test
    @DisplayName("Raíz cuadrada NaN")
    void testSqrtNaN() {
        double resultado = calculator.sqrt(Double.NaN);
        assertTrue(Double.isNaN(resultado), "La raíz de NaN debe ser NaN");
    }
}
