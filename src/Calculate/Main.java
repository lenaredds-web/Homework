package Calculate;
import java.util.Scanner;
//Сделайте интерфейс , в котором будет 1 метод "вычислить" с двумя целочисленными параметрами и целочисленным результатом
//
//Сделайте 4 класса, реализующих этот интерфейс:
//
//Сумматор
//Делитель
//Умножитель
// Вычитатель



    interface Calculable {
        int calculate(int a, int b);
    }



    class Adder implements Calculable { // Сумматор
        @Override
        public int calculate(int a, int b) {
            return a + b;
        }
    }

    class Subtractor implements Calculable { // Вычитатель
        @Override
        public int calculate(int a, int b) {
            return a - b;
        }
    }

    class Multiplier implements Calculable { // Умножитель
        @Override
        public int calculate(int a, int b) {
            return a * b;
        }
    }

    class Divider implements Calculable { // Делитель
        @Override
        public int calculate(int a, int b) {
            if (b == 0) {
                System.out.print("Ошибка: на ноль делить нельзя! ");
                return 0;
            }
            return a / b;
        }
    }


    public class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);


            System.out.println("Введите первое число:");
            int num1 = scanner.nextInt();

            System.out.println("Введите второе число:");
            int num2 = scanner.nextInt();


            Calculable sum = new Adder();
            Calculable sub = new Subtractor();
            Calculable mul = new Multiplier();
            Calculable div = new Divider();

            System.out.println("\n--- РЕЗУЛЬТАТЫ ВЫЧИСЛЕНИЙ ---");


            System.out.println("Сумма: " + sum.calculate(num1, num2));
            System.out.println("Разность: " + sub.calculate(num1, num2));
            System.out.println("Произведение: " + mul.calculate(num1, num2));
            System.out.println("Частное: " + div.calculate(num1, num2));

            scanner.close();
        }
    }

