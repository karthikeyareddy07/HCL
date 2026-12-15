import java.util.*;

class otp {
    public static void main(String[] args) {
        /*
         * int otp = (int) (Math.random() * 90000) + 10000;
         * System.out.println("Your OTP is: " + otp);
         */
        int digits = 5;
        Random random = new Random();
        int min = (int) Math.pow(10, digits - 1);
        int max = (int) Math.pow(10, digits);
        int otp = min + random.nextInt(max - min);
        System.out.println(otp);
    }
}