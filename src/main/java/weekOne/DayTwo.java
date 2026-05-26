package main.java.weekOne;

import static main.java.Helper.printEmptyLine;

public class DayTwo {
    public static void getNotes() {
        double area1 = Methods.calculateArea(3.5, 7);
        double area2 = Methods.calculateArea(4.0, 10.0);
        double area3 = Methods.calculateArea(12.0, 3.0);

        System.out.println("Area of Triangle 1: " + area1);
        System.out.println("Area of Triangle 2: " + area2);
        System.out.println("Area of Triangle 3: " + area3);

        printEmptyLine();

        Operators.unaryMath();
        Operators.unaryBoolean();
        Operators.arithmetic();
        Operators.andOperator();
        Operators.orOperator();

        printEmptyLine();

        StringBasics.doBasics();
    }
}

class Methods {
    public static double calculateArea(double triangleBase, double triangleHeight) {
        return triangleBase * triangleHeight / 2;
    }
}

class Operators {
    public static void unaryMath() {
        int x = 10;

        System.out.println(x++);
        System.out.println(++x);
        System.out.println(x--);
        System.out.println(--x);
    }

    public static void unaryBoolean() {
        boolean c = true;
        boolean d = false;

        System.out.println(!c);
        System.out.println(!d);
    }

    public static void arithmetic() {
        int a = 10;
        int b = 5;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
    }

    public static void andOperator() {
        int a = 10;
        int b = 5;
        int c = 20;

        System.out.println(a < b && a < c);
        System.out.println(a < b & a < c);
    }

    public static void orOperator() {
        int a = 10;
        int b = 5;
        int c = 20;

        System.out.println(a > b || a < c);
        System.out.println(a > b | a < c);

        System.out.println(a > b || a++ < c);
        System.out.println(a);
        System.out.println(a > b | a++ < c);
        System.out.println(a);
    }
}

class StringBasics {
    public static void doBasics() {
        String cheese = " Cheese ";
        int len = cheese.length();
        System.out.println(len);

        String oldString = "Bitter*black*coffee*sure*is*for*long*days";
        String newString = oldString.replace("*", " ");
        System.out.println(newString);

        String revatureString = "    Revature    ";
        String trimmedString = revatureString.trim();
        System.out.println(trimmedString);

        char character = 'a';
        String str1 = "potatoes";
        String str2 = "vanilla";

        System.out.println(str1.indexOf(character));
        System.out.println(str2.indexOf(character));
        System.out.println(str1.indexOf('x'));

        int x = 2;
        System.out.println("Value of x: " + x);
    }
}