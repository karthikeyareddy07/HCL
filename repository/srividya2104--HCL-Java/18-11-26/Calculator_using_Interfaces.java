import java.util.Scanner;

public class Calculator_using_Interfaces {
    @FunctionalInterface
    interface Cal {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cal add = (a, b) -> a + b;
        Cal sub = (a, b) -> a - b;
        Cal mul = (a, b) -> a * b;
        Cal div = (a, b) -> a / b;

        System.out.print("Enter first number: ");
        int x = sc.nextInt();

        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        System.out.println("Addition       : " + add.calculate(x, y));
        System.out.println("Subtraction    : " + sub.calculate(x, y));
        System.out.println("Multiplication : " + mul.calculate(x, y));

        if (y != 0) {
            System.out.println("Division       : " + div.calculate(x, y));
        } else {
            System.out.println("Division       : Cannot divide by zero");
        }

        sc.close();
    }
}