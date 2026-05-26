package main.java.weekOne;

import static main.java.Helper.printEmptyLine;

public class DayThree {
    public static void getNotes() {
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
}

class FlowControl {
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
