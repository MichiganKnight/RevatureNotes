package main.java;

import java.util.Scanner;

import static main.java.Helper.*;

public class WeekThree {
    public static void getWeekThreeNotes() {
        System.out.println("Week 3 - Day 1 Notes:");
        printEmptyLine();
        DayOne.getDayOneNotes();
        System.out.println("Week 3 - Day 2 Notes:");
        printEmptyLine();
        DayTwo.getDayTwoNotes();
        System.out.println("Week 3 - Day 3 Notes:");
        printEmptyLine();
        DayThree.getDayThreeNotes();
        System.out.println("Week 3 - Day 4 Notes:");
        printEmptyLine();
        DayFour.getDayFourNotes();
        System.out.println("Week 3 - Day 5 Challenges:");
        printEmptyLine();
        DayFive.getChallenges();
    }

    static class DayOne {
        public static void getDayOneNotes() {
            System.out.println("SOLID Design Principles:");
            System.out.println("Open - Closed Principle:");

            OpenClosePrinciple.Vehicle car = new OpenClosePrinciple.Car();
            System.out.println("Car Speed: " + car.accelerate());
            OpenClosePrinciple.Vehicle truck = new OpenClosePrinciple.Truck();
            System.out.println("Truck Speed: " + truck.accelerate());

            printEmptyLine();

            System.out.println("Liskov Substitution Principle:");

            LiskovSubstitutionPrinciple.Penguin penguin = new LiskovSubstitutionPrinciple.Penguin();
            penguin.swim();
            LiskovSubstitutionPrinciple.Flyable albatross = new LiskovSubstitutionPrinciple.Albatross();
            albatross.fly();

            printEmptyLine();

            System.out.println("Interface Segregation Principle (ISP):");

            InterfaceSegregationPrinciple.Bike bike = new InterfaceSegregationPrinciple.Bike();
            bike.accelerate();
            bike.brake();
            InterfaceSegregationPrinciple.Truck truck2 = new InterfaceSegregationPrinciple.Truck();
            truck2.accelerate();
            truck2.brake();
            truck2.openDoors();

            printEmptyLine();

            System.out.println("Dependency Inversion Principle (DIP):");

            DependencyInversionPrinciple.NotificationService notificationService = new DependencyInversionPrinciple.NotificationService();
            notificationService.sendNotification();
            DependencyInversionPrinciple.EmailSender emailSender = new DependencyInversionPrinciple.EmailSender();
            emailSender.send();
            DependencyInversionPrinciple.TextSender textSender = new DependencyInversionPrinciple.TextSender();
            textSender.send();

            printEmptyLine();
        }

        static class OpenClosePrinciple {
            interface Vehicle {
                double accelerate();
            }

            static class Car implements Vehicle {
                int speed;

                @Override
                public double accelerate() {
                    this.speed += 10;

                    return this.speed;
                }
            }

            static class Truck implements Vehicle {
                int speed;

                @Override
                public double accelerate() {
                    this.speed += 5;

                    return this.speed;
                }
            }
        }

        static class LiskovSubstitutionPrinciple {
            static class Bird {}

            interface Flyable {
                void fly();
            }

            static class Penguin extends Bird {
                public void swim() {
                    System.out.println("Swimming!");
                }
            }

            static class Albatross extends Bird implements Flyable {
                @Override
                public void fly() {
                    System.out.println("Flying!");
                }
            }
        }

        static class InterfaceSegregationPrinciple {
            static class Vehicle {
                public void accelerate() {}
                public void brake() {}
            }

            interface Enterable {
                public void openDoors();
            }

            static class Bike extends Vehicle {
                public void accelerate() {
                    System.out.println("Accelerating!");
                }

                public void brake() {
                    System.out.println("Braking!");
                }
            }

            static class Truck extends Vehicle implements Enterable {
                public void accelerate() {
                    System.out.println("Accelerating!");
                }

                public void brake() {
                    System.out.println("Braking!");
                }

                public void openDoors() {
                    System.out.println("Opening Doors!");
                }
            }
        }

        static class DependencyInversionPrinciple {
            static class NotificationService {
                Sendable sender = new EmailSender();

                void sendNotification() {
                    sender.send();
                }
            }

            interface Sendable {
                void send();
            }

            static class EmailSender implements Sendable {
                @Override
                public void send() {
                    System.out.println("Sending Email!");
                }
            }

            static class TextSender implements Sendable {
                @Override
                public void send() {
                    System.out.println("Sending Text!");
                }
            }
        }
    }

    static class DayTwo {
        public static void getDayTwoNotes() {
            System.out.println("Software Development Life Cycle (SDLC)");
        }
    }

    static class DayThree {
        public static void getDayThreeNotes() {
            System.out.println("Linux & Git");
        }
    }

    static class DayFour {
        public static void getDayFourNotes() {
            System.out.println("Databases & SQL:");

            printEmptyLine();

            System.out.println("Database Creation: CREATE DATABASE [database_name]; (CREATE DATABASE employee;)");
            System.out.println("Use Database: USE [database_name]; (USE employee;)");

            printEmptyLine();

            System.out.println("SQL Data Types:");
            System.out.println("CREATE TABLE Employee (");
            System.out.println("    EmployeeID INT,");
            System.out.println("    FirstName VARCHAR(50),");
            System.out.println("    LastName VARCHAR(50),");
            System.out.println("    Gender CHAR(1),");
            System.out.println("    DateOfBirth DATE,");
            System.out.println("    Salary DECIMAL(10, 2),");
            System.out.println("    IsManager BOOLEAN,");
            System.out.println("    DepartmentID INT,");
            System.out.println("    JoinDate TIMESTAMP");
            System.out.println(");");
        }
    }

    static class DayFive {
        public static void getChallenges() {
            System.out.println("Mini-Project (Bank Account):");
            BankMenu.runBank();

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

        static class BankMenu {
            public static void runBank() {
                Scanner userInputScanner = new Scanner(System.in);
                BankService bankService = new BankService();
                boolean banking = true;

                while (banking) {
                    System.out.println("Welcome to the Bank! Please Select an Option:");
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Check Balance");
                    System.out.println("4. Exit");
                    int userChoice = userInputScanner.nextInt();

                    if (userChoice == 1) {
                        double amount = userInputScanner.nextDouble();
                        bankService.deposit(amount);
                    } else if (userChoice == 2) {
                        double amount = userInputScanner.nextDouble();
                        bankService.withdraw(amount);
                    } else if (userChoice == 3) {
                        System.out.println("Current Balance: " + bankService.getBalance());
                    } else if (userChoice == 4) {
                        System.out.println("Goodbye!");
                        banking = false;
                    }
                }
            }
        }

        static class BankService {
            private double balance;

            public BankService() {
                this.balance = 0;
            }

            public void deposit(double amount) {
                this.balance += amount;
            }

            public void withdraw(double amount) {
                if (!(this.balance - amount < 0)) {
                    this.balance -= amount;
                }
            }

            public double getBalance() {
                return this.balance;
            }
        }

        static class Application {
            static Lab lab = new Lab();

            public static void challenge1() {
                int[] nums = {1, 2, 3, 4, 5};
                System.out.println("Average of Array Elements: " + lab.getAvg(nums));
            }

            public static void challenge2() {
                int[] nums = {1, 2, 3, 4, 5};
                System.out.println("Max of Array Elements: " + lab.max(nums));
            }

            public static void challenge3() {
                int[] nums = {1, 2, 3, 4, 5};
                System.out.println("Does Array Contain 3? " + lab.arrayContains(nums, 3));
            }

            public static void challenge4() {
                int[] nums = {1, 2, 3, 4, 5};
                System.out.println("Does Array Not Contain 6? " + lab.arrayDoesNotContain(nums, 6));
            }
        }

        static class Lab {
            public double getAvg(int[] nums) {
                double average = 0;
                double sum = 0;

                for (int i = 0; i < nums.length; i++) {
                    sum += nums[i];
                }

                average = sum / nums.length;

                return average;
            }

            public int max(int[] arr) {
                int max = arr[0];

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] > max) {
                        max = arr[i];
                    }
                }

                return max;
            }

            public boolean arrayContains(int[] arr, int target) {
                boolean contains = false;

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == target) {
                        contains = true;
                    }
                }

                return contains;
            }

            public boolean arrayDoesNotContain(int[] arr, int target) {
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == target) {
                        return false;
                    }
                }

                return true;
            }
        }
    }
}
