import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class StudentResultsExecutor {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        List<Student> students = Arrays.asList(
                new Student("Asha", 86, 91, 88),
                new Student("Kiran", 73, 82, 79),
                new Student("Meera", 95, 89, 93));
        ExecutorService executor = Executors.newFixedThreadPool(2);
        List<Future<StudentResult>> results = new ArrayList<>();

        try {
            for (Student student : students) {
                results.add(executor.submit(() -> StudentResult.from(student)));
            }
            executor.shutdown();

            for (Future<StudentResult> result : results) {
                StudentResult studentResult = result.get();
                System.out.printf(
                        "%s: total=%d, average=%.2f%%%n",
                        studentResult.name,
                        studentResult.total,
                        studentResult.average);
            }
        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }
    }

    private static final class Student {
        private final String name;
        private final int firstMark;
        private final int secondMark;
        private final int thirdMark;

        private Student(String name, int firstMark, int secondMark, int thirdMark) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name is required.");
            }
            validateMark(firstMark);
            validateMark(secondMark);
            validateMark(thirdMark);
            this.name = name;
            this.firstMark = firstMark;
            this.secondMark = secondMark;
            this.thirdMark = thirdMark;
        }

        private static void validateMark(int mark) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            }
        }

        private int total() {
            return firstMark + secondMark + thirdMark;
        }
    }

    private static final class StudentResult {
        private final String name;
        private final int total;
        private final double average;

        private StudentResult(String name, int total, double average) {
            this.name = name;
            this.total = total;
            this.average = average;
        }

        private static StudentResult from(Student student) {
            int total = student.total();
            return new StudentResult(student.name, total, total / 3.0);
        }
    }
}
