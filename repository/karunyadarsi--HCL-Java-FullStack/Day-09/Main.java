
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // 1. Create predefined course list using List.of()
        List<String> courses = List.of(
            "Java",
            "Python",
            "Machine Learning",
            "Data Structures",
            "Web Development"
        );

        // 2. Store student ID and name using Map.of()
        Map<Integer, String> students = Map.of(
            101, "Raghu",
            102, "Doom",
            103, "   Kalyan   ",
            104, "   "
        );

        // 3. Display all available courses
        System.out.println("AVAILABLE COURSES:");
        courses.forEach(System.out::println);

        // 4. Retrieve a student using their ID
        int studentId = 103;

        String name = students.get(studentId);

        System.out.println("\nSTUDENT DETAILS:");
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);

        // 5. Check whether student's name is blank
        String blankName = students.get(104);

        System.out.println("\nIS NAME BLANK?");
        System.out.println(blankName.isBlank());

        // 6. Remove unnecessary spaces using strip()
        System.out.println("\nNAME AFTER STRIP:");
        System.out.println("[" + name.strip() + "]");

        // 7. Print welcome message using repeat()
        System.out.println("\nWELCOME MESSAGE:");
        System.out.println("Welcome to College Registration! ".repeat(2));

        // 8. Display multiple course names using lines()
        String courseNames =
            "Java\nPython\nMachine Learning\nWeb Development";

        System.out.println("\nCOURSES USING LINES():");
        courseNames.lines().forEach(System.out::println);

        // BONUS 1: Try adding a new course
        System.out.println("\nBONUS: ADDING A COURSE");

        try {
            courses.add("Cloud Computing");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add course! List is immutable.");
        }

        // BONUS 2: Try updating a student name
        System.out.println("\nBONUS: UPDATING STUDENT NAME");

        try {
            students.put(101, "Arjun");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot update student! Map is immutable.");
        }
    }
}
