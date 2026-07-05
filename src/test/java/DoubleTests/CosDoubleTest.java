package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CosDoubleTest {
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
    void testCosOfZeroShouldReturnOne() {
        // cos(0) = 1.0
        assertEquals(1.0, calculator.cos(0.0), DELTA);
    }

    @Test
    void testCosOfPiShouldReturnNegativeOne() {
        // cos(PI) = -1.0 (180 grados)
        assertEquals(-1.0, calculator.cos(Math.PI), DELTA);
    }

    @Test
    void testCosOf90DegreesShouldApproachZero() {
        // cos(PI / 2) = 0.0 (90 grados)
        assertEquals(0.0, calculator.cos(Math.PI / 2.0), DELTA);
    }
}
