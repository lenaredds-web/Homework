package PrygucheePuteshestvie;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


    class Point {
        long x;
        long y;

        public Point(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    public class Hopper {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);



            System.out.print("Введите количество точек в маршруте (N): ");
            int n = scanner.nextInt();


            System.out.print("Введите первую координату лягушки (x): ");
            long bx = scanner.nextLong();
            System.out.print("Введите вторую координату лягушки (y): ");
            long by = scanner.nextLong();
            System.out.print("Введите длину языка лягушки (L): ");
            long l = scanner.nextLong();


            List<Point> route = new ArrayList<>();
            System.out.print("Введите координаты " + n + " точек перемещения Тёмы через пробел (по 2 числа на строку):");
            for (int i = 0; i < n; i++) {
                long ax = scanner.nextLong();
                long ay = scanner.nextLong();
                route.add(new Point(ax, ay));
            }


            long maxDistSquared = l * l;


               boolean isEaten = route.stream().anyMatch(point -> {

                long dx = point.x - bx;
                long dy = point.y - by;


                long distanceSquared = dx * dx + dy * dy;


                return distanceSquared <= maxDistSquared;
            });


            if (isEaten) {
                System.out.println("О, неееееет, Тёма съеден"); // Тёму съели
            } else {
                System.out.println("Фуф, Тёма смог убежать");  // Тёма выжил
            }

            scanner.close();
        }
    }
