public class PrimitiveOperatorLab {
    public static void main(String[] args) {
        final double taxRate = 0.05;
        int[] itemPrices = {125, 240, 85, 310};
        int subtotal = 0;

        for (int itemPrice : itemPrices) {
            subtotal += itemPrice;
        }

        double tax = subtotal * taxRate;
        double total = subtotal + tax;
        int roundedTotal = (int) Math.round(total);
        boolean qualifiesForFreeShipping = total >= 700;
        char currencySymbol = '$';

        System.out.println("Currency: " + currencySymbol);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + total);
        System.out.println("Rounded total: " + roundedTotal);
        System.out.println("Free shipping: " + qualifiesForFreeShipping);
    }
}
