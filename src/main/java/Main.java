package main.java;

import java.util.Scanner;

import static main.java.Helper.*;

public class Main {
    public static void main(String[] args) {
        printLineBreak();

        System.out.println("Revature PEP Notes");

        printLineBreak();

        getWeek();
    }

    private static void getWeek() {
        System.out.print("Choose a Week (1-12): ");
        Scanner scanner = new Scanner(System.in);

        int week = scanner.nextInt();

        if (week >= 1 && week <= 12) {
            getNotes(week);
        } else {
            System.out.println("Invalid Week");
        }
    }



    private static void getNotes(int week) {
        printLineBreak();

        switch (week) {
            case 1:
                System.out.println("Week 1 Notes:");
                printLineBreak();
                WeekOne.getWeekOneNotes();

                break;
            case 2:
                System.out.println("Week 2 Notes:");
                printLineBreak();
                WeekTwo.getWeekTwoNotes();

                break;
            case 3:
                System.out.println("Week 3 Notes:");
                printLineBreak();
                WeekThree.getWeekThreeNotes();

                break;
            default:
                break;
        }
    }
}
