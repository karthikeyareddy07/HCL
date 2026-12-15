import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Hashtable;

public class map {
    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();
        students.put(101, "Valli");
        students.put(102, "Ravi");
        students.put(103, "Priya");
        for (Integer id : students.keySet()) {
            System.out.println(id);
        }
        for (String name : students.values()) {
            System.out.println(name);
        }
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(
                    entry.getKey() + " : " + entry.getValue());
        }

        TreeMap<Integer, String> student = new TreeMap<>();
        student.put(103, "Priya");
        student.put(101, "Valli");
        student.put(102, "Ravi");
        System.out.println(student);
        System.out.println(student.firstKey());
        System.out.println(student.lastKey());
        System.out.println(student.higherKey(102));
        System.out.println(student.lowerKey(102));

        Map<Integer, String> Student = new Hashtable<>();
        Student.put(101, "Valli");
        Student.put(102, "Ravi");
        System.out.println(Student);
    }
}
