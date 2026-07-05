package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TgDoubleTest {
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
    void testTgOfZeroShouldReturnZero() {
        assertEquals(0.0, calculator.tg(0.0), DELTA);
    }

    @Test
    void testTgOf45DegreesShouldReturnOne() {
        double fortyFiveDegrees = Math.PI / 4.0;
        assertEquals(1.0, calculator.tg(fortyFiveDegrees), DELTA);
    }

    @Test
    void testTgOfNegativeAngleShouldReturnNegativeResult() {
        double negativeFortyFiveDegrees = -Math.PI / 4.0;
        assertEquals(-1.0, calculator.tg(negativeFortyFiveDegrees), DELTA);
    }

    @Test
    void testTgInDifferentQuadrants() {
        assertEquals(-1.0, calculator.tg(3.0 * Math.PI / 4.0), DELTA);
        assertEquals(1.0, calculator.tg(5.0 * Math.PI / 4.0), DELTA);
    }

    @Test
    void testTgAt90DegreesAsymptote() {
        double ninetyDegrees = Math.PI / 2.0;
        double result = calculator.tg(ninetyDegrees);

        org.junit.jupiter.api.Assertions.assertTrue(result > 1e15,
                "La tangente de 90 grados debería aproximarse al infinito debido a la precisión flotante");
    }
}
