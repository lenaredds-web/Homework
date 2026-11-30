package Zadach;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
import java.lang.Exception;


//1. Запросить у пользователя параметры (массу и объем) ДВУХ Предметов. Вывести максимальную плотность этих предметов.
// 2. Запросить у пользователя параметры (массу и объем) ТРЕХ Предметов, сравнить их плотности:
// Если все плотности равны, вывести "все плотности равны"
// Если любые 2 плотности равны, вывести "два плотности равны"
// Если все плотности разные, вывести "плотности разные"
// 3. Запросить у пользователя параметры (массу и объем) 5 Предметов
// Вычислить и вывести среднюю плотность
// Сохранить в классе, название которого содержит вашу фамилию (латиницей)!
// Публичный класс сохраняется в одноименном файле с расширением .java
// Этот файл можно найти в Проводнике и "вручную" загрузить на github в репозиторий KR_1
public class Part2 {

    static void main(String[] args)  {
        Scanner scanner=new Scanner(System.in);
        System.out.println("введите число от 1 до 3");
       var operation = scanner.nextInt();  // выполняемая операция

        int a = 10, b = 6;  // числа, над которыми выполняется операция

        // результат операции
        var result = switch (operation)
        {
            case 1 -> {
                System.out.println("a + b");
                yield a + b;
            }
            case 2 -> {
                System.out.println("a - b");
                yield a - b;
            }
            case 3 -> {
                System.out.println("a * b");
                yield a * b;
            }
            case 4 -> {
                System.out.println("a / b");
                yield (double)a/(double)b;
            }
            default -> 0;
        };

        System.out.println(result);  // 16
    }
}

