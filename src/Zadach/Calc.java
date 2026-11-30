package Zadach;

import java.util.Scanner;

public class Calc {
    static void main(String[] args){
        System.out.println("Калькулятор");
        double a = 12.5, b = 60;
        Scanner scanner = new Scanner(System.in);
        System.out.println("введите число a " );
        a = scanner.nextDouble();


        System.out.println("введите число b " );
        b = scanner.nextDouble();
        printDiv(b, a);
        printDiv(a, b);
        System.out.println(sum(a,b));
        System.out.println(sum("Grisha","Misha"));
    }
    static String sum(String name1, String name2){
        return name1+" " +name2;
    }

    static void printDiv(double x, double y)
    {
        System.out.println("Результат деления = " + x / y);
    }
    static double sum(double x, double y) {return  x+y;}
}

