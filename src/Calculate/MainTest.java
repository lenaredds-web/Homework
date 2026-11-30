package Calculate;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculable adder;
    private Calculable subtractor;
    private Calculable multiplier;
    private Calculable divider;


    @BeforeEach
    void setUp() {
        adder = new Adder();
        subtractor = new Subtractor();
        multiplier = new Multiplier();
        divider = new Divider();
    }

    @Test
    void testAdder() {
        assertEquals(8, adder.calculate(5, 3), "5 + 3 должно быть 8");
        assertEquals(2, adder.calculate(5, -3), "5 + (-3) должно быть 2");
        assertEquals(0, adder.calculate(0, 0), "0 + 0 должно быть 0");
    }

    @Test
    void testSubtractor() {
        assertEquals(6, subtractor.calculate(10, 4), "10 - 4 должно быть 6");
        assertEquals(-6, subtractor.calculate(4, 10), "4 - 10 должно быть -6");
    }

    @Test
    void testMultiplier() {
        assertEquals(20, multiplier.calculate(4, 5), "4 * 5 должно быть 20");
        assertEquals(0, multiplier.calculate(0, 15), "Умножение на 0 дает 0");
        assertEquals(-15, multiplier.calculate(-3, 5), "-3 * 5 должно быть -15");
    }

    @Test
    void testDividerNormal() {
        assertEquals(5, divider.calculate(10, 2), "10 / 2 должно быть 5");
        assertEquals(-5, divider.calculate(-10, 2), "-10 / 2 должно быть -5");
    }

    @Test
    void testDividerIntegerDivision() {

        assertEquals(3, divider.calculate(7, 2), "7 / 2 в Java дает 3, так как тип int");
    }

    @Test
    void testDividerByZero() {

        assertEquals(0, divider.calculate(5, 0), "Деление на ноль должно вернуть 0 (заглушку)");


    }
}