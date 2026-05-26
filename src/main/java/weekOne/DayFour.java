package main.java.weekOne;

import java.util.Arrays;

public class DayFour {
    public static void getNotes() {
        System.out.println("Arrays");

        DisplayingArrays.display();
    }
}

class DisplayingArrays {
    public static void display() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(arr.length);
    }
}