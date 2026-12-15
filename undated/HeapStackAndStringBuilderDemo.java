public class HeapStackAndStringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder receipt = new StringBuilder();
        ReceiptLine firstLine = new ReceiptLine("Tea", 2);
        receipt.append("Receipt\n");
        appendLine(receipt, firstLine);

        for (int line = 2; line <= 3; line++) {
            appendLine(receipt, new ReceiptLine("Item " + line, line));
        }

        System.out.print(receipt);
        Object temporaryObject = new StringBuilder("temporary");
        temporaryObject = null;
        System.out.println("An unreachable object is eligible for garbage collection.");
        System.out.println("Method locals and parameters live in stack frames.");
        System.out.println("ReceiptLine and StringBuilder instances are heap objects.");

        Runtime runtime = Runtime.getRuntime();
        System.out.println("Maximum heap bytes: " + runtime.maxMemory());
        System.out.println("Used heap estimate: "
                + (runtime.totalMemory() - runtime.freeMemory()));
        System.out.println("The JVM chooses whether and when to reclaim eligible objects.");
    }

    private static void appendLine(StringBuilder receipt, ReceiptLine line) {
        receipt.append(line.name).append(" x ").append(line.quantity).append('\n');
    }

    private static final class ReceiptLine {
        private final String name;
        private final int quantity;

        private ReceiptLine(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }
    }
}
