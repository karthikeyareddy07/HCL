
public class calculator{

    // Addition
    static int add(int a, int b) {
        return a + b;
    }
    //subtract
    static int sub(int a, int b) {
        return a * b;
    }
    // Multiplication
    static int mul(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("Addition: " + add(1, 2));
        System.out.println("Subtraction: " + sub(5, 3));
        System.out.println("Multiplication: " + mul(4, 6));
    }
}