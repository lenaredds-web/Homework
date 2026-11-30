package Rectangle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RectangleTest {

    @Test
    void TestGetArea() {

    Rectangle rect = new Rectangle(5,10);
    double actualArea = rect.getArea();
    assertEquals(50.0, actualArea, "Площадь должна быть 50");
}
    @Test
    void TestGetPerimeter() {
        Rectangle rect = new Rectangle(4,6);
        assertEquals(20.0, rect.getPerimeter(), "Периметр должен быть 20");
    }
@Test
void testZeroDeiensions (){
        Rectangle rect = new Rectangle(0,5);
        assertEquals((0.0), rect.getArea(), "Площадь должна быть 0");
}

}