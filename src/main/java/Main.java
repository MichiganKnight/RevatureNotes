package main.java;

import main.java.weekOne.*;

import java.util.Scanner;

import static main.java.Helper.*;

public class Main {
    public static void main(String[] args) {
        printLineBreak();

        System.out.println("Revature PEP Notes");

        printLineBreak();
        printEmptyLine();

        getWeek();
    }

    private static void getWeek() {
        System.out.print("Choose a Week (1-12): ");
        Scanner scanner = new Scanner(System.in);

        int week = scanner.nextInt();

        if (week >= 1 && week <= 12) {
            getDay(week);
        } else {
            System.out.println("Invalid Week");
        }
    }

    private static void getDay(int week) {
        System.out.print("Choose a Day (1-5): ");
        Scanner scanner = new Scanner(System.in);

        int day = scanner.nextInt();

        if (day >= 1 && day <= 5) {
            getDayNotes(week, day);
        } else {
            System.out.println("Invalid Day");
        }
    }

    private static void getDayNotes(int week, int day) {
        printLineBreak();
        printEmptyLine();

        switch (week) {
            case 1:
                switch (day) {
                    case 1:
                        DayOne.getNotes();

                        break;
                    case 2:
                        DayTwo.getNotes();

                        break;
                    case 3:
                        DayThree.getNotes();

                        break;
                    case 4:
                        DayFour.getNotes();

                        break;
                    case 5:
                        DayFive.getChallenges();

                        break;
                    default:
                        break;
                }

            default:
                break;
        }
    }
}
