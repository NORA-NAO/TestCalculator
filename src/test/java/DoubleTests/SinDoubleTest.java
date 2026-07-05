package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SinDoubleTest {
    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    private final double DELTA = 1e-9;

    @Test
    void testSinOfZeroShouldReturnZero() {
        assertEquals(0.0, calculator.sin(0.0), DELTA);
    }

    @Test
    void testSinOf90DegreesShouldReturnOne() {
        // sin(PI / 2) = 1.0 (90 grados)
        assertEquals(1.0, calculator.sin(Math.PI / 2.0), DELTA);
    }

    @Test
    void testSinOf270DegreesShouldReturnNegativeOne() {
        // sin(3 * PI / 2) = -1.0 (270 grados)
        assertEquals(-1.0, calculator.sin(3.0 * Math.PI / 2.0), DELTA);
    }
}
