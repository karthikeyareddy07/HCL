@FunctionalInterface
interface welcomemsg {
    void display();
}

@FunctionalInterface
interface gstcal {
    double calgst(double price);
}

@FunctionalInterface
interface bill {
    double billgen(double price, int quantity);
}

@FunctionalInterface
interface disc {
    double calcdisc(double amount);
}

@FunctionalInterface
interface finalbill {
    double lastfinal(double amount);
}

public class shopping {
    public static void main(String[] args) {
        welcomemsg msg = () -> System.out.println("Welcome to the Shopping Application");
        gstcal gst = price -> price * 0.18;
        bill billgen = (price, quantity) -> price * quantity;
        disc discount = amount -> amount * 0.10;
        finalbill fb = amount -> amount + gst.calgst(amount) - discount.calcdisc(amount);

        double price = 500.0;
        int quantity = 2;

        msg.display();
        double baseAmount = billgen.billgen(price, quantity);
        double gstAmount = gst.calgst(baseAmount);
        double discountAmount = discount.calcdisc(baseAmount);
        double totalPayable = fb.lastfinal(baseAmount);

        System.out.println("Base Amount : " + baseAmount);
        System.out.println("GST (18%)   : " + gstAmount);
        System.out.println("Discount(10%): " + discountAmount);
        System.out.println("Final Bill  : " + totalPayable);
    }
}