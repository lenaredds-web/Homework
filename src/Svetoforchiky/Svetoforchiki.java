package Svetoforchiky;

import java.util.Scanner;
//В подземелье M тоннелей и N перекрестков, каждый тоннель соединяет какие-то два перекрестка.
// Мышиный король решил поставить по светофору в каждом тоннеле перед каждым перекрестком.
// Напишите программу, которая посчитает, сколько светофоров должно быть установлено на каждом из перекрестков.
// Перекрестки пронумерованы числами от 1 до N.
//
//Входные данные
//Во входном файле INPUT.TXT записано два числа N и M (0 < N ≤ 100, 0 ≤ M ≤ N*(N-1)/2).
// В следующих M строках записаны по два числа i и j (1 ≤ i,j ≤ N), которые означают, что перекрестки i и j соединены тоннелем.
// Можно считать, что любые два перекрестка соединены не более, чем одним тоннелем. Нет тоннелей от перекрестка i до него самого.
//Ввод
//7 10
//5 1
//3 2
//7 1
//5 2
//7 4
//6 5
//6 4
//7 5
//2 1
//ожидаемый результат
// 5 3	3 3 2 2 5 2 3




public class Svetoforchiki {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // вести данные (для удобства проверки)
        System.out.print("Введите N (перекрестки) и M (тоннели) через пробел: ");
        int n = sc.nextInt();
        int m = sc.nextInt();

        System.out.println("Введите " + m + " пар чисел (тоннели) через пробел или Enter:");

        // Создаем объект Подземелье
        Dungeon dungeon = new Dungeon(n);

        // Читаем M тоннелей из консоли
        for (int k = 0; k < m; k++) {
            int i = sc.nextInt();
            int j = sc.nextInt();
            dungeon.addTunnel(i, j);
        }

          System.out.print("Ответ: ");
        dungeon.printResult();

        sc.close();
    }
}

// Класс Подземелье
class Dungeon {
    Intersection[] crossroads;

    public Dungeon(int n) {
        crossroads = new Intersection[n + 1]; /// прибавляем 1 потому что начальный индекс 0
        for (int i = 1; i <= n; i++) {
            crossroads[i] = new Intersection(i);
        }
    }

    public void addTunnel(int i, int j) {
        crossroads[i].addLight();
        crossroads[j].addLight();
    }

    public void printResult() {
        for (int i = 1; i < crossroads.length; i++) {
            System.out.print(crossroads[i].getLights() + " ");
        }
        System.out.println(); // Переход на новую строку
    }
}

// Класс Перекресток
class Intersection {
    int id;
    int lights;

    public Intersection(int id) {
        this.id = id;
        this.lights = 0;
    }

    public void addLight() {
        lights++;
    }

    public int getLights() {
        return lights;
    }
}