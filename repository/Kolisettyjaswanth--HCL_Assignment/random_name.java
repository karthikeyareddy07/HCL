
import java.util.*;

public class random_name {
    public static void main(String[] args) {
        Random random = new Random();
        String[] cars = { "Volvo", "BMW", "Ford", "Mazda" };
        int index = random.nextInt(cars.length);
        System.out.println(cars[index]);
    }
}