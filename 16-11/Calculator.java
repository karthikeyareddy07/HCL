import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two numbers: ");
            if (!input.hasNextDouble()) {
                System.out.println("Please enter a valid first number.");
                return;
            }
            double first = input.nextDouble();
            if (!input.hasNextDouble()) {
                System.out.println("Please enter a valid second number.");
                return;
            }
            double second = input.nextDouble();

            System.out.println("Addition: " + (first + second));
            System.out.println("Subtraction: " + (first - second));
            System.out.println("Multiplication: " + (first * second));
        }
    }
}
