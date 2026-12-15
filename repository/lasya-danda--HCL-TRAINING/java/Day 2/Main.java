
public class Main {

    @FunctionalInterface
    interface Cal{
        int calculate(int a, int b);
    }

    public static void main(String[] args) {
        Cal add=(a,b)->a+b;

        Cal mul=(a,b)->a*b;
        System.out.println("addition: " + add.calculate(1,2));
        System.out.println("Multiplication: " + mul.calculate(1,2));
    }
}