import java.util.function.*;

public class Main2 {
    public static void main(String[] args) {
        String coustname = "Bhaiii";
        double price = 9000;
        int age = 90;
        Predicate<Integer> eligible = a -> a >= 18;
        Function<Double, Double> discount = p -> p - (p * 0.10);
        Consumer<String> confirm = name ->
            System.out.println("Order placed by " + name);
        Supplier<String> message = () -> "Welcome to our Shopping Store!";

        if (eligible.test(age)) {

            double finalprice = discount.apply(price);

            System.out.println(message.get());

            confirm.accept(coustname);

            System.out.println("Original Price: " + price);
            System.out.println("Final Price: " + finalprice);

        } else {
            System.out.println("Not eligible to place order");
        }
        Consumer<String> print = System.out::println;
        print.accept("Thank you!");
    }
}