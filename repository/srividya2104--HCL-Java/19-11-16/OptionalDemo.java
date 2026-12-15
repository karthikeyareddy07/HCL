import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        String username = null;
        String name = "srividya";

        Optional<String> user1 = Optional.of(name);
        System.out.println("--- 1. Optional.of(name) ---");
        System.out.println("isPresent(): " + user1.isPresent()); 
        System.out.println("isEmpty(): " + user1.isEmpty());     
        System.out.println("get(): " + user1.get());             

        user1.ifPresent(val -> System.out.println("Welcome " + val));

        Optional<String> user2 = Optional.ofNullable(username);
        System.out.println("\n--- 2. Optional.ofNullable(username) ---");
        System.out.println("isPresent(): " + user2.isPresent()); // false
        System.out.println("isEmpty():  " + user2.isEmpty());     // true

        user2.ifPresent(val -> System.out.println("Welcome " + val));

        System.out.println("orElseGet(): " + user2.orElseGet(() -> "default value"));

        Optional<String> user3 = Optional.empty();
        System.out.println("\n--- 3. Optional.empty() ---");
        System.out.println("orElse(): " + user3.orElse("there is no data"));
    }
}