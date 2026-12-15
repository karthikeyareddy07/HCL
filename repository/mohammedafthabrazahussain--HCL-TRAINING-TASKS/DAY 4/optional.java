
import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {

        String name = null;

        Optional<String> user = Optional.ofNullable(name);

        System.out.println("Is Present: " + user.isPresent());

        System.out.println("Is Empty: " + user.isEmpty());

        user.ifPresent(value ->
            System.out.println("Welcome " + value)
        );

        String username = user.orElse("Guest");

        System.out.println("Username: " + username);

        String result = user.orElseGet(() -> "Default User");

        System.out.println("Result: " + result);

        Optional<String> user1 = Optional.of("Rahul");

        System.out.println("User: " + user1.get());
    }
}
