package main.java.weekOne;

public class DayOne {
    public static void getNotes() {
        HelloWorld.helloWorld();
        Entities.dogBark();
    }
}

class HelloWorld {
    public static void helloWorld() {
        System.out.println("Hello World!");
    }
}

class Entities {
    public static void dogBark() {
        Dog dog = new Dog();
        String dogBarking = dog.bark();

        System.out.println(dogBarking);
    }
}

class Dog {
    int age;

    String bark() {
        return "WOOF!";
    }
}
