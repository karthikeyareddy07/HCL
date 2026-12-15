import java.util.Optional;

public class OptionalContactLookup {
    public static void main(String[] args) {
        String providedEmail = args.length > 0 ? args[0] : null;
        Optional<String> email = Optional.ofNullable(providedEmail)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .filter(value -> value.indexOf('@') > 0);

        email.ifPresent(value -> System.out.println("Contact email: " + value));
        System.out.println("Contact: " + email.orElse("not provided"));
    }
}
