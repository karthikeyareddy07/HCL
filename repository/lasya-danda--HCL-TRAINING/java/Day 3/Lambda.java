@FunctionalInterface
interface Operation {
    void execute();
}

@FunctionalInterface
interface Square {
    int calculate(int a);
}

@FunctionalInterface
interface Addition {
    int add(int a, int b);
}

public class Lambda {
    public static void main(String[] args) {

        // No parameters
        Operation welcome = () -> System.out.println("Welcome!");

        // One parameter
        Square square = n -> n * n;

        // Two parameters
        Addition addition = (a, b) -> a + b;

        // Multiple statements inside lambda
        Addition mul = (a, b) -> {
            int result = a * b;
            return result;
        };

        welcome.execute();

        System.out.println("Square: " + square.calculate(9));

        System.out.println("Addition: " + addition.add(10, 20));

        System.out.println("Multiplication: " + mul.add(5, 4));
    }
}