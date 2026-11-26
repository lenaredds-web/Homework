package Rectangle;

//Сделать класс Прямоугольник с полями ширина и длина
//и методами получения периметра и площади
//Сделать список прямоугольников
//Просить пользователя вводить параметры новых прямоугольников, пока он не введет отрицательное число
//Когда будет введено отрицательное число, нужно будет
//1) вывести список запомненных прямоугольников
//2) подсчитать среднюю площадь

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return height * width;
    }

    public double getPerimeter() {
        return (width + height)*2;
    }

  public String toString () {
      return String.format("Прямоугольник [Ширина: %2f, Длина: %2f, Площадь: %2f, Периметр: %2f]", width, height, getArea(), getPerimeter());

  }
  }

    public class Main{
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Rectangle> rectangles = new ArrayList<>();
        System.out.println("Введите параметры прямоугольников (для выхода из программы введите любой нецифровой символ)");
        while (true) {
            System.out.print("Введите ширину: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Выход из программы");
                break;
            }
            double width = scanner.nextDouble();

            System.out.print("Введите длину: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Выход из программы");
                break;
            }
            double height = scanner.nextDouble();
            if (height < 0) {
                break;
        }
            Rectangle rect = new Rectangle(width, height);
            rectangles.add(rect);
            System.out.println("Прямоугольник добавлен!\n");
    }
        System.out.println("Список сохраненных прямоугольников");
        if (rectangles.isEmpty()) {
            System.out.println("Список пуст. Вы не добавили ни одного прямоугольника.");
        } else {
            for (Rectangle r : rectangles) {
                System.out.println(r);
            }
            double averageArea = rectangles.stream()
                                           .mapToDouble(Rectangle::getArea)
                                           .average()
                                           .orElse(0.0);
            System.out.printf("Средняя площадь всех прямоугольников: %.2f\n", averageArea);
        }
        scanner.close();
}
    }