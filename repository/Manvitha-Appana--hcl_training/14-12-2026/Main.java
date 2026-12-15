
import java.util.*;

class Main {
    public static void main(String[] args) {

        // 1. Predefined course list using List.of()
        List<String> courses = List.of("Java", "Python", "Big Data", "DBMS");

        // 2. Store student details using Map.of()
        Map<Integer, String> students = Map.of(
            101, "Manvitha",
            102, "Raghu",
            103, "   ",
            104, "   Priya   "
        );

        // 3. Display all available courses
        System.out.println("Available Courses:");
        for (String course : courses) {
            System.out.println(course);
        }

        // 4. Retrieve student using ID
        int id = 101;

        System.out.println("\nStudent Details:");
        System.out.println("Student Name: " + students.get(id));

        // 5. Check whether name is blank using isBlank()
        String name = students.get(103);

        if (name.isBlank()) {
            System.out.println("\nStudent name is blank");
        }

        // 6. Remove unnecessary spaces using strip()
        String studentName = students.get(104);
        System.out.println("Name after strip(): " + studentName.strip());

        // 7. Welcome message using repeat()
        System.out.println("\n" + "Welcome! ".repeat(3));

        // 8. Display multiple courses using lines()
        String courseNames = "Java\nPython\nBig Data\nDBMS";

        System.out.println("\nCourses using lines():");
        courseNames.lines().forEach(System.out::println);

        // Bonus 1: Try adding a course
        try {
            courses.add("C++");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot add course: " + e);
        }

        // Bonus 2: Try updating student name
        try {
            students.put(101, "Appana");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot update student: " + e);
        }
    }
}
