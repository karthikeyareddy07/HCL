import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

public class LambdaOperations {
    public static void main(String[] args) {
        Runnable welcome = () -> System.out.println("Lambda examples");
        IntUnaryOperator square = value -> value * value;
        IntBinaryOperator add = (left, right) -> left + right;
        IntBinaryOperator multiply = (left, right) -> {
            int product = left * right;
            return product;
        };

        welcome.run();
        System.out.println("Square: " + square.applyAsInt(7));
        System.out.println("Sum: " + add.applyAsInt(18, 24));
        System.out.println("Product: " + multiply.applyAsInt(6, 9));
    }
}
