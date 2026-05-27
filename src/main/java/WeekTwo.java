package main.java;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

import static main.java.Helper.*;

public class WeekTwo {
    public static void getWeekTwoNotes() {
        System.out.println("Week 2 - Day 1 Notes:");
        printLineBreak();
        DayOne.getDayOneNotes();
        System.out.println("Week 2 - Day 2 Notes:");
        printLineBreak();
        DayTwo.getDayTwoNotes();
        System.out.println("Week 2 - Day 3 Notes:");
        printLineBreak();
        DayThree.getDayThreeNotes();
        System.out.println("Week 2 - Day 4 Notes:");
        printLineBreak();
        DayFour.getDayFourNotes();
        System.out.println("Week 2 - Day 5 Challenges:");
        printLineBreak();
        DayFive.getChallenges();
    }

    static class DayOne {
        public static void getDayOneNotes() {
            System.out.println("Casting:");
            System.out.println(Casting.intToShort(200));
            System.out.println(Casting.intToDouble(200));
            System.out.println(Casting.intToByte(200));

            printEmptyLine();

            System.out.println("Constructor Class:");
            ConstructorClass.print();
        }

        static class Casting {
            public static short intToShort(int num) {
                return (short) num;
            }

            public static double intToDouble(int num) {
                return (double) num;
            }

            public static byte intToByte(int num) {
                return (byte) num;
            }
        }

        static class ConstructorClass {
            String name;

            public ConstructorClass(String name) {
                this.name = name;
            }

            public static void print() {
                ConstructorClass constructorClass = new ConstructorClass("Drew");

                System.out.println(constructorClass.name);
            }
        }
    }

    static class DayTwo {
        public static void getDayTwoNotes() {
            System.out.println("Wrapper Classes:");
            WrapperClasses.print();

            printEmptyLine();

            System.out.println("Exception Handling:");
            ExceptionHandling.simpleExceptions();

            printEmptyLine();

            System.out.println("Custom Exception: (DISABLED)");
            //CustomException.BicycleDriver.rideBicycle();
        }

        static class WrapperClasses {
            public static void print() {
                byte a = 1;
                Byte byteObj = Byte.valueOf(a);

                int b = 10;
                Integer intObj = Integer.valueOf(b);

                float c = 18.6f;
                Float floatObj = Float.valueOf(c);

                double d = 250.5;
                Double doubleObj = Double.valueOf(d);

                char e = 'a';
                Character charObj = Character.valueOf(e);

                System.out.println("Values of Wrapper Objects (Printing as Objects):");
                System.out.println("Byte Object: " + byteObj);
                System.out.println("Integer Object: " + intObj);
                System.out.println("Float Object: " + floatObj);
                System.out.println("Double Object: " + doubleObj);
                System.out.println("Character Object: " + charObj);

                byte bv = byteObj;
                int iv = intObj;
                float fv = floatObj;
                double dv = doubleObj;
                char cv = charObj;

                printEmptyLine();

                System.out.println("Unwrapped Values (Printing as Data Types):");
                System.out.println("Byte Value: " + bv);
                System.out.println("Integer Value: " + iv);
                System.out.println("Float Value: " + fv);
                System.out.println("Double Value: " + dv);
                System.out.println("Character Value: " + cv);
            }
        }

        static class ExceptionHandling {
            public static void simpleExceptions() {
                try {
                    throwManyExceptions(3);
                } catch (FileNotFoundException e) {
                    System.out.println("File Not Found Exception");
                } catch (IOException e) {
                    System.out.println("IO Exception");
                } catch (Exception e) {
                    System.out.println("General Exception");
                } finally {
                    System.out.println("Finally Block Always Runs");
                }
            }

            public static void throwManyExceptions(int i) throws Exception {
                switch (i) {
                    case 1: throw new IOException();
                    case 2: throw new ClassNotFoundException();
                    case 3: throw new FileNotFoundException();
                    default: throw new Exception();
                }
            }
        }

        static class CustomException {
            static class BicycleDriver {
                public static void rideBicycle() {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        ie.printStackTrace();
                    } finally {
                        System.out.println("Finally Block Always Runs");
                    }

                    printEmptyLine();

                    System.out.println("After Finally Block");

                    printEmptyLine();

                    Bicycle myBike = new Bicycle();
                    System.out.println("Gear: " + myBike.gear + " | Speed: " + myBike.speed);

                    myBike.speedUp(24);
                    System.out.println("Gear: " + myBike.gear + " | Speed: " + myBike.speed);

                    myBike.speedUp(2);
                    System.out.println("Gear: " + myBike.gear + " | Speed: " + myBike.speed);

                    try {
                        myBike.slowDown(26);
                    } catch (NegativeSpeedException e) {
                        myBike.speed = 0;
                        myBike.gear = 1;

                        e.printStackTrace();
                    }

                    System.out.println("Gear: " + myBike.gear + " | Speed: " + myBike.speed);
                }
            }

            static class Bicycle {
                public int speed = 0;
                public int gear = 1;

                public static String bikeShop = "RevaBikes";
                public static final int MAX_SPEED = 25;
                public static final int MAX_GEAR = 3;

                public void speedUp(int increment) {
                    if (this.speed + increment > MAX_SPEED) {
                        speed = 25;
                        gear = 3;

                        System.out.println("Cannot Exceed Max Speed of " + MAX_SPEED + " and Max Gear of " + MAX_GEAR);

                        return;
                    } else {
                        this.speed += increment;
                        gear = gear < MAX_GEAR ? gear + 1 : 3;
                    }
                }

                public void slowDown(int decrement) throws NegativeSpeedException {
                    if (this.speed - decrement < 0) {
                        throw new NegativeSpeedException();
                    } else {
                        this.speed -= decrement;
                        gear = gear > 1 ? gear - 1 : 1;
                    }
                }
            }
        }

        static class NegativeSpeedException extends Exception {
            private static final long serialVersionUID = 1L;

            public NegativeSpeedException() {
                super("Cannot Go a Negative Speed!");
            }
        }
    }

    static class DayThree {
        public static void getDayThreeNotes() {
            System.out.println("Inheritance:");

            Inheritance.KidsBicycle kidsBicycle = new Inheritance.KidsBicycle(26, 1, 0, 2);
            kidsBicycle.addTrainingWheels();
            System.out.println("Number of Training Wheels: " + kidsBicycle.trainingWheels);

            printEmptyLine();

            System.out.println("Polymorphism:");
            System.out.println("Static Polymorphism:");
            Polymorphism.StaticPolymorphism.display('a');
            Polymorphism.StaticPolymorphism.display('a', 10);

            printLineBreak();

            System.out.println("Dynamic Polymorphism:");
            Polymorphism.DynamicPolymorphism.Dog dog = new Polymorphism.DynamicPolymorphism.Dog();
            dog.animalSound();

            printEmptyLine();
        }

        static class Inheritance {
            static class Bicycle {
                public int cadence;
                public int gear;
                public int speed;

                public Bicycle(int cadence, int gear, int speed) {
                    this.cadence = cadence;
                    this.gear = gear;
                    this.speed = speed;
                }

                public void setCadence(int cadence) {
                    this.cadence = cadence;
                }

                public void setGear(int gear) {
                    this.gear = gear;
                }

                public void applyBrake(int decrement) {
                    this.speed -= decrement;
                }

                public void speedUp(int increment) {
                    this.speed += increment;
                }
            }

            static class MountainBike extends Bicycle {
                public int seatHeight;

                public MountainBike(int cadence, int gear, int speed, int seatHeight) {
                    super(cadence, gear, speed);
                    this.seatHeight = seatHeight;
                }

                public void setSeatHeight(int seatHeight) {
                    this.seatHeight = seatHeight;
                }
            }

            static class KidsBicycle extends Bicycle {
                public int trainingWheels;

                public KidsBicycle(int cadence, int gear, int speed, int trainingWheels) {
                    super(cadence, gear, speed);
                    this.trainingWheels = trainingWheels;
                }

                public void addTrainingWheels() {
                    this.trainingWheels = 2;
                }

                public void removeTrainingWheels() {
                    this.trainingWheels = 0;
                }
            }
        }

        static class Polymorphism {
            static class StaticPolymorphism {
                public static void display(char c) {
                    System.out.println(c);
                }

                public static void display(char c, int num) {
                    System.out.println("Char: " + c + " | Num: " + num);
                }
            }

            static class DynamicPolymorphism {
                static class Animal {
                    public void animalSound() {
                        System.out.println("Default Animal Sound");
                    }
                }

                static class Dog extends Animal {
                    public void animalSound() {
                        System.out.println("Woof!");
                    }
                }

                static class Cat extends Animal {}
            }
        }
    }

    static class DayFour {
        public static void getDayFourNotes() {
            System.out.println("Encapsulation:");

            Encapsulation encapsulation = new Encapsulation();
            encapsulation.setNumOfEmployees(10000);
            System.out.println("Number of Employees: " + encapsulation.getNumOfEmployees());

            printEmptyLine();

            System.out.println("Abstraction:");
            Abstraction.Shape shape1 = new Abstraction.Circle("Red", 2.2);
            Abstraction.Shape shape2 = new Abstraction.Rectangle("Blue", 5.5, 3.3);

            printEmptyLine();

            System.out.println(shape1.toString());
            System.out.println(shape2.toString());

            printEmptyLine();

            System.out.println("Interfaces:");
            Interfaces.swimmer();

            printEmptyLine();

            System.out.println("Lists:");
            Lists.print();
        }

        static class Encapsulation {
            private int numOfEmployees = 0;

            public void setNumOfEmployees(int count) {
                if (count < 0) {
                    throw new IllegalArgumentException("Employee Count Cannot be Negative");
                }

                numOfEmployees = count;
            }

            public int getNumOfEmployees() {
                return numOfEmployees;
            }
        }

        static class Abstraction {
            static abstract class Shape {
                String color;

                abstract double area();
                public abstract String toString();

                public Shape(String color) {
                    System.out.println("Shape Constructor Called");
                    this.color = color;
                }

                public String getColor() {
                    return color;
                }
            }

            static class Circle extends Shape {
                double radius;

                public Circle(String color, double radius) {
                    super(color);
                    this.radius = radius;

                    System.out.println("Circle Constructor Called");
                }

                @Override
                public double area() {
                    return Math.PI * Math.pow(radius, 2);
                }

                @Override
                public String toString() {
                    return "Circle Color: " + super.getColor() + " | Area: " + area();
                }
            }

            static class Rectangle extends Shape {
                double length;
                double width;

                public Rectangle(String color, double length, double width) {
                    super(color);
                    this.length = length;
                    this.width = width;

                    System.out.println("Rectangle Constructor Called");
                }

                @Override
                public double area() {
                    return length * width;
                }

                @Override
                public String toString() {
                    return "Rectangle Color: " + super.getColor() + " | Area: " + area();
                }
            }
        }

        static class Interfaces {
            static class Mammal {

            }

            static class Whale extends Mammal implements Swimmer {
                @Override
                public void swim() {
                    System.out.println("Swimming");
                }
            }

            public interface Swimmer {
                void swim();

                default void dive() {
                    System.out.println("Diving");
                }
            }

            public static void swimmer() {
                Swimmer beluga = new Whale();
                beluga.swim();
                beluga.dive();
            }
        }

        static class Lists {
            public static void print() {
                List<String> list = new ArrayList<>();
                list.add("Hello");
                list.add("How");
                list.add("Are");
                list.add("You");
                list.add("Today?");

                System.out.println(list);
                System.out.println("Size: " + list.size());
                System.out.println("First Element: " + list.get(0));
                System.out.println("Last Element: " + list.get(list.size() - 1));

                printEmptyLine();
                System.out.println("Sublists:");

                List<String> sublist = list.subList(1, 3);
                System.out.println("Sublist: " + sublist);

                printEmptyLine();
                System.out.println("Iterating Through List:");

                for (String element : list) {
                    System.out.println(element);
                }

                ListIterator<String> forwards = list.listIterator();
                while (forwards.hasNext()) {
                    System.out.println(forwards.next());
                }

                ListIterator<String> backwords = list.listIterator();
                while (backwords.hasPrevious()) {
                    System.out.println(backwords.previous());
                }
            }
        }
    }

    static class DayFive {
        public static void getChallenges() {
            System.out.println("Mini-Project (Guessing Game):");
            GameMenu.print();

            printEmptyLine();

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
        }

        static class GameMenu {
            public static void print() {
                Scanner userInput = new Scanner(System.in);
                GameService gameService = new GameService();

                boolean playing = true;

                System.out.println("Welcome to the Guessing Game!\n(Answer is NOT the First 3 Digits of Pi!)");
                printEmptyLine();

                while (playing) {
                    System.out.print("Enter a Number: ");

                    double guessNumber = userInput.nextDouble();
                    boolean correct = gameService.checkGuess(guessNumber);

                    if (correct) {
                        System.out.println("Correct! Thanks for Playing!");
                        playing = false;
                    } else {
                        System.out.println("Incorrect!");
                    }
                }
            }
        }

        static class GameService {
            public double secretNumber;

            public GameService() {
                secretNumber = 3.14;
            }

            public boolean checkGuess(double guessNumber) {
                if (guessNumber == secretNumber) {
                    return true;
                } else {
                    return false;
                }
            }
        }

        static class Application {
            static Lab lab = new Lab();

            public static void challenge1() {
                System.out.println("Should 'admin' Login with 'password'? (True)");
                System.out.println(lab.login("admin", "password"));
                System.out.println("Should 'user' Login with 'pass123'? (False)");
                System.out.println(lab.login("user", "pass123"));
                System.out.println("Should 'user' Login with 'password'? (True)");
                System.out.println(lab.login("user", "password"));
                System.out.println("Should 'user' Login with 'mypass'? (False)");
                System.out.println(lab.login("user", "mypass"));
            }

            public static void challenge2() {
                int[] arr = {5, 6, 7, 8};
                System.out.println("After Setting All Elements to {5, 6, 7, 8} to 2 - Array Should Be: {2, 2, 2, 2}");
                lab.set(arr, 2);
                System.out.println(Arrays.toString(arr));
            }

            public static void challenge3() {
                int[] arr = {4, 5, 6, 7};
                System.out.println("Current Array Returns {4, 5, 6, 7} - Should be 4 5 6 7");
                System.out.println(lab.arrayToString(arr));
            }

            public static void challenge4() {
                int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                System.out.println("Sum of Array Elements: " + lab.sum(arr));
            }
        }

        static class Lab {
            public boolean login(String username, String password) {
                if (username.equals("admin") && password.equals("password")) {
                    return true;
                } else if (username.equals("user") && password.equals("password")) {
                    return true;
                } else {
                    return false;
                }
            }

            public void set(int[] arr, int n) {
                for (int i = 0; i < arr.length; i++) {
                    arr[i] = n;
                }
            }

            public String arrayToString(int[] nums) {
                String str = "";

                for (int i = 0; i < nums.length; i++) {
                    str += nums[i] + " ";
                }

                return str;
            }

            public int sum(int[] arr) {
                int sum = 0;

                for (int i = 0; i < arr.length; i++) {
                    sum += arr[i];
                }

                return sum;
            }
        }
    }
}
