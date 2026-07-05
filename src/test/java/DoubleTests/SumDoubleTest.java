package DoubleTests;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumDoubleTest {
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
    @DisplayName("Suma de doubles: manejo de decimales")
    public void testSumDouble (){
        assertEquals(10d, calculator.sum(7d, 3d),0.0001);
        assertEquals(-5d, calculator.sum(-3d,-2d), 0.0001);
        assertEquals(0, calculator.sum(5d, -5d),0.0001);
    }

}
