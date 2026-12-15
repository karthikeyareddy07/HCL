import java.util.Optional;

public class optional {
    public static void main(String[] args) {
        String username = null;
        String name = "Likhita";
        // Create an Optional object
        // Optional<String> user = Optional.ofNullable(username);

        // System.out.println(user.isPresent());
        // System.out.println(user.isEmpty());
        
        // user.isPresent(name->System.out.println("Welcome"+ username));

        // System.out.println(
        //     user.orElseget()->"default value")
        // );

        Optional<String> user1 = Optional.of(name);

        System.out.println(user1.get());
    }
}
