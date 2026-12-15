import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CollectionPatternsDemo {
    public static void main(String[] args) {
        List<Book> readingList = new ArrayList<>(Arrays.asList(
                new Book("B-20", "River Maps", 18.50),
                new Book("B-05", "Quiet Forests", 14.25),
                new Book("B-12", "River Maps", 18.50)));
        Set<String> uniqueTitles = new LinkedHashSet<>();
        Map<String, Integer> copiesBySku = new HashMap<>();
        Queue<String> checkoutQueue = new ArrayDeque<>();

        for (Book book : readingList) {
            uniqueTitles.add(book.title);
            copiesBySku.put(book.sku, copiesBySku.getOrDefault(book.sku, 0) + 1);
        }

        Iterator<Book> iterator = readingList.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().price < 15.00) {
                iterator.remove();
            }
        }

        readingList.sort(Comparator.comparingDouble(book -> book.price));
        List<Book> sortedBySku = new ArrayList<>(readingList);
        Collections.sort(sortedBySku);
        checkoutQueue.offer("Asha");
        checkoutQueue.offer("Dev");

        System.out.println("Unique titles: " + uniqueTitles);
        System.out.println("Copies by SKU: " + copiesBySku);
        System.out.println("Filtered and sorted books: " + readingList);
        System.out.println("Books sorted by SKU: " + sortedBySku);
        System.out.println("Next in checkout queue: " + checkoutQueue.poll());
    }

    private static final class Book implements Comparable<Book> {
        private final String sku;
        private final String title;
        private final double price;

        private Book(String sku, String title, double price) {
            this.sku = sku;
            this.title = title;
            this.price = price;
        }

        @Override
        public int compareTo(Book other) {
            return sku.compareTo(other.sku);
        }

        @Override
        public String toString() {
            return sku + " " + title + " ($" + price + ")";
        }
    }
}
