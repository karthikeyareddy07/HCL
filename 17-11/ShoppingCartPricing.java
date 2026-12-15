import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.UnaryOperator;

public class ShoppingCartPricing {
    public static void main(String[] args) {
        BigDecimal itemPrice = new BigDecimal("84.95");
        int quantity = 3;
        UnaryOperator<BigDecimal> discountRule =
                amount -> amount.multiply(new BigDecimal("0.10"));
        UnaryOperator<BigDecimal> taxRule =
                amount -> amount.multiply(new BigDecimal("0.05"));

        BigDecimal subtotal = itemPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal discount = discountRule.apply(subtotal).setScale(2, RoundingMode.HALF_UP);
        BigDecimal taxableAmount = subtotal.subtract(discount);
        BigDecimal tax = taxRule.apply(taxableAmount).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = taxableAmount.add(tax);

        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: $" + subtotal.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Discount: $" + discount.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Tax: $" + tax.setScale(2, RoundingMode.HALF_UP));
        System.out.println("Amount due: $" + total);
    }
}
