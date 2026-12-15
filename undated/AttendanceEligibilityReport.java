import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class AttendanceEligibilityReport {
    public static void main(String[] args) {
        List<Trainee> trainees = Arrays.asList(
                new Trainee("Asha", 92),
                new Trainee("Dev", 68),
                new Trainee("Meera", 81),
                new Trainee("Ravi", 74));
        Predicate<Trainee> mayAttendAssessment = trainee -> trainee.attendance >= 75;

        trainees.stream()
                .filter(mayAttendAssessment)
                .forEach(trainee -> System.out.println(
                        trainee.name + " is eligible at " + trainee.attendance + "% attendance."));

        long eligibleCount = trainees.stream().filter(mayAttendAssessment).count();
        System.out.println("Eligible trainees: " + eligibleCount + "/" + trainees.size());
    }

    private static final class Trainee {
        private final String name;
        private final int attendance;

        private Trainee(String name, int attendance) {
            if (attendance < 0 || attendance > 100) {
                throw new IllegalArgumentException("Attendance must be between 0 and 100.");
            }
            this.name = name;
            this.attendance = attendance;
        }
    }
}
