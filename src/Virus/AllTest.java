package Virus;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;


import static org.junit.jupiter.api.Assertions.assertEquals;

class AllTest {

    private Cell a;
    private Cell b;

    @BeforeEach
    void setUp() {
        a = new Cell(0, 0, "Красный");
        b = new Cell(3, 4, "Белый");
    }

    @Test
    void testEuclideanCenter() {
        DistanceStrategy strategy = new EuclideanCenter();

        double expected = 5.0;
        double actual = strategy.calculate(a, b);


        assertEquals(expected, actual, 0.001, "Евклидово расстояние центров неверно");
    }

    @Test
    void testEuclideanCorner() {
        DistanceStrategy strategy = new EuclideanCorner();

        double expected = Math.sqrt(41);
        double actual = strategy.calculate(a, b);

        assertEquals(expected, actual, 0.001, "Евклидово расстояние углов неверно");
    }

    @Test
    void testManhattan() {
        DistanceStrategy strategy = new Manhattan();

        double expected = 7.0;
        double actual = strategy.calculate(a, b);

        assertEquals(expected, actual, 0.001, "Манхэттенское расстояние неверно");
    }

    @Test
    void testMoore() {
        DistanceStrategy strategy = new Moore();

        double expected = 4.0;
        double actual = strategy.calculate(a, b);

        assertEquals(expected, actual, 0.001, "Расстояние Мура неверно");
    }
}