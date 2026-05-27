package test.java;

import org.junit.jupiter.api.*;

public class WeekOneTests {
    static Lab lab;

    @Nested
    class AddTest {
        @BeforeEach
        public void setUp() {
            lab = new Lab();
        }

        @Test
        public void addTest1() {
            int input1 = 1;
            int input2 = 2;
            int expected = 3;

            int actual = lab.addNumbers(input1, input2);

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void addTest2() {
            int input1 = 10;
            int input2 = 20;
            int expected = 30;

            int actual = lab.addNumbers(input1, input2);

            Assertions.assertEquals(expected, actual);
        }
    }

    @Nested
    class SubtractTest {
        @BeforeEach
        public void setUp() {
            lab = new Lab();
        }

        @Test
        public void subtractTest1() {
            double input1 = 1.1;
            double input2 = 0.1;
            double expected = 1.0;

            double actual = lab.subtractNumbers(input1, input2);

            Assertions.assertEquals(expected, actual, 0.1);
        }

        @Test
        public void subtractTest2() {
            double input1 = 10.1;
            double input2 = 2.1;
            double expected = 7.9;

            double actual = lab.subtractNumbers(input1, input2);

            Assertions.assertEquals(expected, actual, 0.1);
        }

        @Test
        public void subtractTest3() {
            double input1 = 10.1;
            double input2 = 10.1;
            double expected = 0.0;

            double actual = lab.subtractNumbers(input1, input2);

            Assertions.assertEquals(expected, actual, 0.1);
        }
    }

    @Nested
    class GreaterOrLesserTest {
        @BeforeEach
        public void setUp() {
            lab = new Lab();
        }

        @Test
        public void greaterOrLesserTest1() {
            int input1 = 0;
            int input2 = 0;
            String expected = "Equal";
            String actual = lab.decide(input1, input2);

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void greaterOrLesserTest2() {
            int input1 = 1;
            int input2 = 0;
            String expected = "Greater";
            String actual = lab.decide(input1, input2);

            Assertions.assertEquals(expected, actual);
        }

        @Test
        public void greaterOrLesserTest3() {
            int input1 = 0;
            int input2 = 1;
            String expected = "Lesser";
            String actual = lab.decide(input1, input2);

            Assertions.assertEquals(expected, actual);
        }
    }

    @Nested
    class FizzBuzzTest {
        @BeforeEach
        public void setUp() {
            lab = new Lab();
        }

        @Test
        public void FizzBuzzTest1() {
            int num = 5;
            String target = "Buzz";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
        }

        @Test
        public void FizzBuzzTest2() {
            int num = 9;
            String target = "Fizz";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
        }

        @Test
        public void FizzBuzzTest3() {
            int num = 27;
            String target = "Fizz";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
        }

        @Test
        public void FizzBuzzTest4() {
            int num = 30;
            String target = "FizzBuzz";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
        }

        @Test
        public void FizzBuzzTest5() {
            int num = 28;
            String target = "";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
        }

        @Test
        public void FizzBuzzTest6() {
            int num = 2;
            String target = "";

            Assertions.assertEquals(target, lab.FizzBuzzGen(num));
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
