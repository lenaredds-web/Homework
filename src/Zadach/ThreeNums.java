package Zadach;

public class ThreeNums {
static void main() {
    IO.println("Введите 3 целых числа");
    // Чтение чисел при помощи пакета IO:
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());
    int c = Integer.parseInt(IO.readln());
    IO.println("a - b = " + (a-b));
    System.out.println("b-c = " + (b-a));
    System.out.println("c-b= " + (b-c));

}
}
//вне тела метода нельзя употреблять вызовы тфункции