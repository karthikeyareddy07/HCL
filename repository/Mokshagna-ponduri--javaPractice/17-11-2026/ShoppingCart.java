@FunctionalInterface
interface Operation {
    void execute();
}

@FunctionalInterface
interface Calculate {
    double calculate(double price);
}

@FunctionalInterface
interface Bill {
    double calculate(double price, int quantity);
}

public class ShoppingCart{
    public static void main(String[] args) {

        // 1. No parameter - Welcome message
        Operation welcome = () -> {
            System.out.println("Welcome to Shopping Application!");
        };

        // 2. One parameter - Calculate 18% GST
        Calculate gst = price -> price * 0.18;

        // 3. Two parameters - Calculate total bill
        Bill total = (price, quantity) -> price * quantity;

        // 4. Single expression - Calculate 10% discount
        Calculate discount = price -> price * 0.10;

        // 5. Multiple statements - Final payable amount
        Calculate finalAmount = price -> {
            double discountAmount = price * 0.10;
            double payable = price - discountAmount;
            return payable;
        };

        // Executing all lambda expressions
        double price = 1000;
        int quantity = 2;

        welcome.execute();

        System.out.println("GST Amount: " + gst.calculate(price));

        System.out.println("Total Bill: " + total.calculate(price, quantity));

        System.out.println("10% Discount: " + discount.calculate(price));

        System.out.println("Final Payable Amount: " + finalAmount.calculate(price));
    }
}
