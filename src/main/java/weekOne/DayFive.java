package main.java.weekOne;

public class DayFive {
    public static void getChallenges() {
        Application.challenge1();
    }
}

class Application {
    public static void challenge1() {
        Lab lab = new Lab();
        System.out.println("Lab Produces Result of 9 + 10:");
        int result = lab.addNumbers(9, 10);
        System.out.println(result);
    }
}

class Lab {
    public int addNumbers(int a, int b) {
        return a + b;
    }
}