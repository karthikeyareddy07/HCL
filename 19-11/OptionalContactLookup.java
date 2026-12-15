import java.util.Optional;

public class OptionalContactLookup {
    public static void main(String[] args) {
        String providedEmail = args.length > 0 ? args[0] : null;
        Optional<String> email = Optional.ofNullable(providedEmail)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .filter(OptionalContactLookup::hasBasicEmailFormat);

        email.ifPresent(value -> System.out.println("Contact email: " + value));
        System.out.println("Contact: " + email.orElse("not provided"));
    }

    private static boolean hasBasicEmailFormat(String value) {
        int separator = value.indexOf('@');
        return separator > 0
                && separator == value.lastIndexOf('@')
                && separator < value.length() - 1
                && value.indexOf('.', separator) > separator + 1
                && !value.endsWith(".")
                && value.chars().noneMatch(Character::isWhitespace);
    }
}
