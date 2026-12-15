import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.List;

public class GenericsAndAutoCloseable {
    public static void main(String[] args) {
        Pair<String, Integer> stockItem = new Pair<>("Notebook", 12);
        System.out.println(stockItem.first() + " quantity: " + stockItem.second());

        List<Integer> prices = Arrays.asList(120, 85, 210, 95);
        System.out.println("Total price: " + sum(prices));
        System.out.println("Highest price: " + maximum(prices));
        printValue("Generic methods work with different types.");

        String text = "Generics keep values type-safe.\nResources close automatically.";
        try (BufferedReader reader = new BufferedReader(new StringReader(text))) {
            reader.lines().forEach(System.out::println);
        } catch (IOException exception) {
            System.err.println("Could not read the sample text: " + exception.getMessage());
        }
    }

    private static <T> void printValue(T value) {
        System.out.println(value);
    }

    private static double sum(List<? extends Number> values) {
        double total = 0;
        for (Number value : values) {
            total += value.doubleValue();
        }
        return total;
    }

    private static <T extends Comparable<? super T>> T maximum(List<T> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("At least one value is required.");
        }

        T largest = values.get(0);
        for (int index = 1; index < values.size(); index++) {
            if (values.get(index).compareTo(largest) > 0) {
                largest = values.get(index);
            }
        }
        return largest;
    }

    private static final class Pair<A, B> {
        private final A first;
        private final B second;

        private Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        private A first() {
            return first;
        }

        private B second() {
            return second;
        }
    }
}
