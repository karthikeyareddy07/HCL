import java.util.*;

public class mapof {
    public static void main(String[] args) {

        Map<Integer, String> students = Map.of(
            101, "Raghu",
            102, "Kiran",
            103, "Arun"
        );

        System.out.println(students);

        // students.put(104, "John");
        // UnsupportedOperationException
    }
}