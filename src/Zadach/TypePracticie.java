package Zadach;

public class TypePracticie {
     static void main(String[] args) {
         byte bb = 12;
         short s = 129;
         double price = 99.99;
         int a = 7;
         int aa = (int)price;
         int b = 2;
         int aaa = (int) Math.ceil(price);
         long l = a;
         float f = 3.14f;
         char c = '6';
         boolean ok = true;
         System.out.println(bb + "byte "+ s +"short "+ a +"int "+ l +"long "+ f +"float "+ price +"double "+ c +"char "+ ok +" boolean");
Integer e = 1000;
Integer ee = 1000;
         System.out.println("сравниваем Integer e = 1000 Integer ee = 1000 через equals - получаем  - "  +e.equals(ee));
         System.out.println("сравниваем Integer e = 1000 Integer ee = 1000 через == и получаем - " +(e ==ee));
         System.out.println("Сложение 7+2=" +(a+b));
         System.out.println("Вычитание a-b=" +(a-b));
         System.out.println("Умножение a*b=" +(a*b));
         System.out.println("Деление  получается цельночисленный ответ, если дробное, то нужен хотябы 1 double   a/b=" +(a/b));
         System.out.println("% b%a=" +(b%a));
         System.out.println("a/2.0=" +(a/2.0));
         System.out.println("Умножение a*b=" +(a*b));
         System.out.println("double price = 99.99, а если привести ее к int, то равна  " +(aa));
         System.out.println("double price = 99.99, а если привести ее к int, по правилам математики, то равна  " +(aaa));
     }
}
