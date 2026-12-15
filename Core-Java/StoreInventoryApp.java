import java.util.ArrayList;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class StoreInventoryApp {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.add(new Item("P-310", "Desk lamp", new BigDecimal("29.99"), 8));
        inventory.add(new Item("P-120", "USB cable", new BigDecimal("6.50"), 25));
        inventory.add(new Item("P-205", "Laptop stand", new BigDecimal("34.00"), 4));

        inventory.sell("P-120", 3);
        for (Item item : inventory.itemsSortedByPrice()) {
            System.out.println(item);
        }
        System.out.println("Total units in stock: " + inventory.totalUnits());
    }

    private static final class Inventory {
        private final Map<String, Item> itemsBySku = new TreeMap<>();

        private void add(Item item) {
            Objects.requireNonNull(item, "Item is required.");
            if (itemsBySku.containsKey(item.sku)) {
                throw new IllegalArgumentException("Duplicate SKU: " + item.sku);
            }
            itemsBySku.put(item.sku, item);
        }

        private void sell(String sku, int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be positive.");
            }
            if (sku == null || sku.trim().isEmpty()) {
                throw new IllegalArgumentException("SKU is required.");
            }
            sku = sku.trim();
            Item item = itemsBySku.get(sku);
            if (item == null) {
                throw new IllegalArgumentException("Unknown SKU: " + sku);
            }
            if (quantity > item.quantity) {
                throw new IllegalStateException("Not enough stock for " + sku);
            }
            item.quantity -= quantity;
        }

        private List<Item> itemsSortedByPrice() {
            List<Item> items = new ArrayList<>(itemsBySku.values());
            Collections.sort(items);
            return items;
        }

        private long totalUnits() {
            long total = 0;
            for (Item item : itemsBySku.values()) {
                total += item.quantity;
            }
            return total;
        }
    }

    private static final class Item implements Comparable<Item> {
        private final String sku;
        private final String name;
        private final BigDecimal price;
        private int quantity;

        private Item(String sku, String name, BigDecimal price, int quantity) {
            if (sku == null || sku.trim().isEmpty()) {
                throw new IllegalArgumentException("SKU is required.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Item name is required.");
            }
            if (price == null) {
                throw new IllegalArgumentException("Price is required.");
            }
            if (price.signum() < 0 || quantity < 0) {
                throw new IllegalArgumentException("Price and stock cannot be negative.");
            }
            this.sku = sku.trim();
            this.name = name.trim();
            this.price = price;
            this.quantity = quantity;
        }

        @Override
        public int compareTo(Item other) {
            int priceOrder = price.compareTo(other.price);
            return priceOrder != 0 ? priceOrder : sku.compareTo(other.sku);
        }

        @Override
        public String toString() {
            return sku + " | " + name + " | $" + price + " | stock: " + quantity;
        }
    }
}
