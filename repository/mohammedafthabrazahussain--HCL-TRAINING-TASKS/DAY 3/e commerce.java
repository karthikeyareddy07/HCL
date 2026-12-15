
import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        String conname = "Afthab";
        double price = 7500;
        int age = 25;

        Predicate<Integer> eligible = a -> a >= 18;

        Function<Double, Double> discount = p -> p - (p * 0.15);

        Consumer<String> confirm = name -> System.out.println("Order placed by " + name);

        Supplier<Integer> orderId = () -> new Random().nextInt(9000) + 1000;

        if (eligible.test(age)) {
            double finalprice = discount.apply(price);

            confirm.accept(conname);

            System.out.println("Order ID: " + orderId.get());

            System.out.println("Final Price: " + finalprice);

            Consumer<String> print = System.out::println;

            print.accept("Thank you for shopping!");
        }
    }
}
