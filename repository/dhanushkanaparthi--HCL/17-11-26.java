import java.util.*;

// Functional Interface - No Parameters
@FunctionalInterface
interface Welcome {
    void display();
}

// Functional Interface - One Parameter
@FunctionalInterface
interface GST {
    double calculateGST(double price);
}

// Functional Interface - Multiple Parameters
@FunctionalInterface
interface TotalBill {
    double calculateTotal(double price, int quantity);
}

// Functional Interface - Single Expression
@FunctionalInterface
interface Discount {
    double calculateDiscount(double amount);
}

// Functional Interface - Multiple Statements
@FunctionalInterface
interface FinalAmount {
    double calculateFinalAmount(double amount);
}

public class Main {
    public static void main(String[] args) {

        double price = 1000;
        int quantity = 2;

        // 1. Welcome Message (No Parameters)
        Welcome welcome = () -> 
            System.out.println("Welcome to ABC Shopping!");

        // 2. Calculate 18% GST (One Parameter)
        GST gst = p -> p * 0.18;

        // 3. Calculate Total Bill (Multiple Parameters)
        TotalBill totalBill = (p, q) -> p * q;

        // 4. Calculate 10% Discount (Single Expression)
        Discount discount = amount -> amount * 0.10;

        // 5. Final Payable Amount (Multiple Statements)
        FinalAmount finalAmount = amount -> {
            double discountValue = amount * 0.10;
            double payable = amount - discountValue;
            return payable;
        };

        // Execute
        welcome.display();

        double gstAmount = gst.calculateGST(price);
        double total = totalBill.calculateTotal(price, quantity);
        double discountAmount = discount.calculateDiscount(total);
        double payable = finalAmount.calculateFinalAmount(total);

        // Display Results
        System.out.println("Product Price : " + price);
        System.out.println("Quantity      : " + quantity);
        System.out.println("GST (18%)     : " + gstAmount);
        System.out.println("Total Bill    : " + total);
        System.out.println("Discount(10%) : " + discountAmount);
        System.out.println("Final Amount  : " + payable);
    }
}