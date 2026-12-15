import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Vector;

public class list {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Valli");
        students.add("Bubu");
        students.add("Rito");
        students.add("Rito");
        students.add(3, "Bunu");
        students.set(3, "Bunnu");
        students.remove("Rito");
        System.out.println(students);
        System.out.println(students.get(2));

        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
        for (String student : students) {
            System.out.println(student);
        }
        students.forEach(student -> System.out.println(student));

        List<String> student = new LinkedList<>();

        student.add("Sri");
        student.add("Baba");
        student.add("Monkey");
        student.add("Sadhvik");
        student.addFirst("Bunnu");
        student.addLast("Rito");

        System.out.println(student);
        System.out.println(student.getFirst());
        System.out.println(student.getLast());
        System.out.println(student.get(2));
        student.removeFirst();
        student.removeLast();
        student.remove(1);
        System.out.println(student);

        Vector<String> Student = new Vector<>();

        Student.add("Bubu");
        Student.add("Vidya");
        Student.add("Rito");

        System.out.println(Student);
    }
}