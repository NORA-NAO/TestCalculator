package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class DivDoubleTest {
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
    @DisplayName("División caso normal")
    void testDivDouble() {
        assertEquals(2.5, calculator.div(5.0, 2.0));
    }

    @Test
    @DisplayName("División con decimal")
    void testDivDoubleDecimal() {
        double expectedResult = 0.333333;
        double delta = 0.000001;
        assertEquals(expectedResult, calculator.div(1.0, 3.0), delta,
                "La división debe ser precisa dentro del margen de tolerancia establecido");
    }

    @Test
    @DisplayName("División 0 entre 0")
    void testDivDoubleNaN() {
        double resultado = calculator.div(0.0, 0.0);
        assertTrue(Double.isNaN(resultado), "Cero entre cero debe producir NaN");
    }
}
