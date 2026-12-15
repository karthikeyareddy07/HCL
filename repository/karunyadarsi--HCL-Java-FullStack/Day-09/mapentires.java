
import java.util.Map;

public class mapentires {
    public static void main(String[] args) {

        Map<Integer, String> students = Map.ofEntries(
            Map.entry(101, "raghu"),
            Map.entry(102, "doom"),
            Map.entry(103, "kalyan"),
            Map.entry(104, "krishna"),
            Map.entry(105, "arjun")
        );

        System.out.println(students);
    }
}
