package main.java;

import static main.java.Helper.*;

public class WeekOne {
    public static void getWeekOneNotes() {
        System.out.println("Week 1 - Day 1 Notes:");
        printLineBreak();
        DayOne.getDayOneNotes();
        System.out.println("Week 1 - Day 2 Notes:");
        printLineBreak();
        DayTwo.getDayTwoNotes();
        System.out.println("Week 1 - Day 3 Notes:");
        printLineBreak();
        DayThree.getDayThreeNotes();
        System.out.println("Week 1 - Day 4 Notes:");
        printLineBreak();
        DayFour.getDayFourNotes();
        System.out.println("Week 1 - Day 5 Challenges:");
        printLineBreak();
        DayFive.getChallenges();
    }

    static class DayOne {
        public static void getDayOneNotes() {
            HelloWorld.helloWorld();
            Entities.dogBark();
        }

        static class HelloWorld {
            public static void helloWorld() {
                System.out.println("Hello World!");
            }
        }

        static class Entities {
            public static void dogBark() {
                Dog dog = new Dog();
                String dogBarking = dog.bark();

                System.out.println(dogBarking);
            }
        }

        static class Dog {
            int age;

            String bark() {
                return "Woof!";
            }
        }
    }

    static class DayTwo {
        public static void getDayTwoNotes() {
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

        static class Methods {
            public static double calculateArea(double triangleBase, double triangleHeight) {
                return triangleBase * triangleHeight / 2;
            }
        }

        static class Operators {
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

        static class StringBasics {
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
    }

    static class DayThree {
        public static void getDayThreeNotes() {
            System.out.println("Flow Control");
            System.out.println("-- If Else --");

            FlowControl.ifElse();

            printEmptyLine();

            System.out.println("-- Switch Case --");

            FlowControl.switchCase();

            printEmptyLine();

            System.out.println("-- For Loop --");

            FlowControl.forLoop();

            printEmptyLine();

            System.out.println("-- While Loop --");

            FlowControl.whileLoop();

            printEmptyLine();

            System.out.println("-- Do-While Loop --");

            FlowControl.doWhileLoop();
        }

        static class FlowControl {
            public static void ifElse() {
                int precipitation = 0;
                int waterOutput = 0;
                int temperature = 80;

                if (precipitation < 20) {
                    if (temperature <= 75) {
                        waterOutput = 30;
                    } else {
                        waterOutput = 45;
                    }
                } else if (precipitation < 31) {
                    if (temperature <= 75) {
                        waterOutput = 10;
                    } else {
                        waterOutput = 25;
                    }
                } else if (precipitation < 56) {
                    if (temperature <= 75) {
                        waterOutput = 0;
                    } else {
                        waterOutput = 15;
                    }
                } else {
                    waterOutput = 0;
                }

                System.out.println("Water Output: " + waterOutput);
            }

            public static void switchCase() {
                int x = 5;

                switch (x) {
                    case 6:
                        System.out.println("Case 6 Ran");
                        break;
                    default:
                        System.out.println("Default Case Ran");
                        break;
                    case 7:
                        System.out.println("Case 7 Ran");
                        break;
                    case 10:
                        System.out.println("Case 10 Ran");
                }
            }

            public static void forLoop() {
                for (int i = 1; i <= 10; i++) {
                    System.out.println(i);
                }
            }

            public static void whileLoop() {
                int x = 1;

                while (x <= 10) {
                    System.out.println(x);
                    x++;
                }
            }

            public static void doWhileLoop() {
                boolean on = false;

                do {
                    System.out.println("Inside Do-While Loop");
                } while (on);
            }
        }
    }

    static class DayFour {
        public static void getDayFourNotes() {
            System.out.println("Arrays");

            DisplayingArrays.display();
        }

        static class DisplayingArrays {
            public static void display() {
                int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                System.out.println(arr.length);
            }
        }
    }

    static class DayFive {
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

        static class Application {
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

        static class Lab {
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
    }
}