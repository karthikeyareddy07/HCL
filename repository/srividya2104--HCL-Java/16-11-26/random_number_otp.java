import java.util.Random;

public class random_number_otp {
    public static void main(String[] args) {
        Random rand = new Random();
        int otp = rand.nextInt(9000) + 1000;
        System.out.println("OTP: " + otp);
    }
}