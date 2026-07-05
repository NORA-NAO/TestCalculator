package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CtgDoubleTest {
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
    void testCtgOf45DegreesShouldReturnOne() {
        double fortyFiveDegrees = Math.PI / 4.0;
        assertEquals(1.0, calculator.ctg(fortyFiveDegrees), DELTA);
    }

    @Test
    void testCtgOf90DegreesShouldReturnZero() {
        double ninetyDegrees = Math.PI / 2.0;
        assertEquals(0.0, calculator.ctg(ninetyDegrees), 1e-15);
    }

}
