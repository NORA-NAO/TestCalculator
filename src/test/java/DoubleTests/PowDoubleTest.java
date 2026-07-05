package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PowDoubleTest {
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
    @DisplayName("Potencia normal")
    void testPow() {
        assertEquals(4.0, calculator.pow(2.0, 2.9), 0.0001);
    }

    @Test
    @DisplayName("Potencia aplica floor hacia abajo")
    void testPowFloor() {
        assertEquals(9.0, calculator.pow(3.0, 2.9));
    }

    @Test
    @DisplayName("Exponente decimal negativo")
    void testPowNegative() {
        assertEquals(0.125, calculator.pow(2.0, -2.1));
    }

    @Test
    @DisplayName("Exponente negativo")
    void testPowZero() {
        assertEquals(1.0, calculator.pow(5.5, 0.0));
        assertEquals(1.0, calculator.pow(9.9, 0.95));
    }

    @Test
    @DisplayName("Base negativa")
    void testPowNegativeBase() {
        assertEquals(16.0, calculator.pow(-4.0, 2.7)); // (-4)^2 = 16.0
        assertEquals(-64.0, calculator.pow(-4.0, 3.1)); // (-4)^3 = -64.0
    }
}
