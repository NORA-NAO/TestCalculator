package LongTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class DivLongTest {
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
    void testDivLong() {
        assertEquals(2L, calculator.div(6L, 3L));
    }

    @Test
    @DisplayName("División por cero lanza NumberFormatException")
    void testDivLongByZero() {
        assertThrows(NumberFormatException.class, () -> calculator.div(10L, 0L));
    }

    @Test
    @DisplayName("División con resultado trunco")
    void testDivLongFloor() {
        assertEquals(2L, calculator.div(5L, 2L), "La división entera debe truncar los decimales");
        assertEquals(0, calculator.div(1L, 3L));
    }

    @Test
    @DisplayName("División con signo negativo")
    void testDivLongSigns() {
        assertEquals(-3L, calculator.div(6L, -2L));
        assertEquals(3L, calculator.div(-6L, -2L));
    }

    @Test
    @DisplayName("NumberFormatException")
    void testDivLongException() {
        NumberFormatException excepcion = assertThrows(NumberFormatException.class, () -> {
            calculator.div(10L, 0);
        });
        assertEquals("Attempt to divide by zero", excepcion.getMessage(),
                "El mensaje de la excepción no coincide");
    }
}
