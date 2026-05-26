package main.java.weekOne;

import static main.java.Helper.printEmptyLine;

public class DayFive {
    public static void getChallenges() {
        System.out.println("Challenge 1:");
        Application.challenge1();

        printEmptyLine();

        System.out.println("Challenge 2:");
        Application.challenge2();

        printEmptyLine();

        System.out.println("Challenge 3:");
        Application.challenge3();

        printEmptyLine();

        System.out.println("Challenge 4:");
        Application.challenge4();

        printEmptyLine();

        System.out.println("Challenge 5:");
        Application.challenge5();
    }
}

class Application {
    static Lab lab = new Lab();

    public static void challenge1() {
        System.out.println("Lab Produces Result of 9 + 10:");
        int result = lab.addNumbers(9, 10);
        System.out.println(result);
    }

    public static void challenge2() {
        System.out.println("Lab Produces Result of 3.1 - 0.2:");
        double result = lab.subtractNumbers(3.1, 0.2);
        System.out.println(result);
    }

    public static void challenge3() {
        System.out.println("Lab Produces this Value when Comparing 3 to 9:");
        String result1 = lab.decide(3, 9);
        System.out.println(result1);

        System.out.println("Lab Produces this Value when Comparing 5 to 5:");
        String result2 = lab.decide(5, 5);
        System.out.println(result2);

        System.out.println("Lab Produces this Value when Comparing 9 to 10:");
        String result3 = lab.decide(9, 10);
        System.out.println(result3);
    }

    public static void challenge4() {
        System.out.println("3 is (Even / Odd):");
        System.out.println(lab.decide(3));

        System.out.println("4 is (Even / Odd):");
        System.out.println(lab.decide(4));
    }

    public static void challenge5() {
        System.out.println("Given 3 - Lab Should Return Fizz:");
        System.out.println(lab.FizzBuzzGen(3));

        System.out.println("Given 5 - Lab Should Return Buzz:");
        System.out.println(lab.FizzBuzzGen(5));

        System.out.println("Given 7 - Lab Should Return Blank Space:");
        System.out.println(lab.FizzBuzzGen(7));

        System.out.println("Given 15 - Lab Should Return FizzBuzz:");
        System.out.println(lab.FizzBuzzGen(15));
    }
}

class Lab {
    public int addNumbers(int a, int b) {
        return a + b;
    }

    public double subtractNumbers(double a, double b) {
        return a - b;
    }

    public String decide(int a, int b) {
        if (a < b) {
            return "Lesser";
        } else if (a > b) {
            return "Greater";
        } else {
            return "Equal";
        }
    }

    public String decide(int n) {
        if (n % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    public String FizzBuzzGen(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        } else {
            return "";
        }
    }
}