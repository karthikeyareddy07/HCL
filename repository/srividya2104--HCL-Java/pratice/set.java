import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class set {
    public static void main(String[] args) {
        Set<Integer> studentIds = new HashSet<>();
        studentIds.add(101);
        studentIds.add(102);
        studentIds.add(103);
        System.out.println(studentIds.add(101));
        studentIds.add(104);
        studentIds.add(102);
        System.out.println(studentIds);

        LinkedHashSet<String> students = new LinkedHashSet<>();
        students.add("Valli");
        students.add("Ravi");
        students.add("Priya");
        students.add("Kiran");
        System.out.println(students);

        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println(numbers.first());
        System.out.println(numbers.last());
        System.out.println(numbers.higher(20));
        System.out.println(numbers.lower(20));
        System.out.println(numbers.ceiling(25));
        System.out.println(numbers.floor(25));
        System.out.println(numbers.pollFirst());
        System.out.println(numbers.pollLast());

        String name = "Valli";
        System.out.println(name.hashCode());
    }
}
