
import java.util.*;

public class Calculator_using_Interfaces {

    @FunctionalInterface
    interface Cal {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        Cal add = (a, b) -> a + b;
        Cal mul = (a, b) -> a * b;
        Cal sub = (a, b) -> a - b;

        Cal div = (a, b) -> {
            if (b == 0) {
                System.out.println("Error: Division by zero is not allowed!");
                return 0;
            }
            return a / b;
        };

        System.out.println("Addition: " + add.calculate(10, 5));
        System.out.println("Multiplication: " + mul.calculate(10, 5));
        System.out.println("Subtraction: " + sub.calculate(10, 5));
        System.out.println("Division: " + div.calculate(10, 0));
    }
}
