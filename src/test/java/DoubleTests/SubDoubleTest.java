package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubDoubleTest {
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
    @DisplayName("Resta de Doubles")
    void testSubDouble() {
        assertEquals(4d, calculator.sub(7d, 3d),0.0001);
        assertEquals(-1d, calculator.sub(-3d,-2d), 0.0001);
        assertEquals(10d, calculator.sub(5d, -5d),0.0001);
        assertEquals(-10d, calculator.sub(-5d,5d), 0.0001);
    }
}
