
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateExample {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalDateTime dateTime = LocalDateTime.now();
        LocalTime time = LocalTime.now();

        System.out.println("1. LocalDate");
        System.out.println("Current date: " + date);
        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Month number: " + date.getMonthValue());
        System.out.println("Day: " + date.getDayOfMonth());
        System.out.println("Day of week: " + date.getDayOfWeek());
        System.out.println("Day of year: " + date.getDayOfYear());
        System.out.println("Leap year: " + date.isLeapYear());

        LocalDate d = LocalDate.of(2026, 11, 29);
        System.out.println("Created date: " + d);
        System.out.println("After 5 days: " + d.plusDays(5));
        System.out.println("Before 2 months: " + d.minusMonths(2));
        System.out.println("Next year: " + d.plusYears(1));
        System.out.println("First day of month: " + d.withDayOfMonth(1));
        System.out.println("Before another date: " + d.isBefore(date));
        System.out.println("After another date: " + d.isAfter(date));
        System.out.println("Equal dates: " + d.isEqual(date));

        System.out.println("\n2. LocalTime");
        System.out.println("Current time: " + time);
        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());
        System.out.println("Nanosecond: " + time.getNano());

        LocalTime t = LocalTime.of(10, 30, 0);
        System.out.println("Created time: " + t);
        System.out.println("After 2 hours: " + t.plusHours(2));
        System.out.println("Before 15 minutes: " + t.minusMinutes(15));
        System.out.println("After 30 seconds: " + t.plusSeconds(30));
        System.out.println("Is before noon: " + t.isBefore(LocalTime.NOON));

        System.out.println("\n3. LocalDateTime");
        System.out.println("Current date and time: " + dateTime);
        System.out.println("Date: " + dateTime.toLocalDate());
        System.out.println("Time: " + dateTime.toLocalTime());
        System.out.println("After 3 days: " + dateTime.plusDays(3));
        System.out.println("After 2 hours: " + dateTime.plusHours(2));
        System.out.println("Before 10 minutes: " + dateTime.minusMinutes(10));

        LocalDateTime dt = LocalDateTime.of(2026, 11, 29, 10, 30);
        System.out.println("Created date and time: " + dt);

        System.out.println("\n4. Date Formatting and Parsing");
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String formatted = dateTime.format(formatter);
        System.out.println("Formatted: " + formatted);
        System.out.println("Parsed: " +
            LocalDateTime.parse(formatted, formatter));

        LocalDate parsedDate = LocalDate.parse("2026-11-29");
        System.out.println("Parsed date: " + parsedDate);

        System.out.println("\n5. Period");
        LocalDate start = LocalDate.of(2025, 1, 10);
        LocalDate end = LocalDate.of(2026, 3, 15);
        Period period = Period.between(start, end);

        System.out.println("Years: " + period.getYears());
        System.out.println("Months: " + period.getMonths());
        System.out.println("Days: " + period.getDays());
        System.out.println("Total months: " + period.toTotalMonths());
        System.out.println("Total days: " + ChronoUnit.DAYS.between(start, end));

        System.out.println("\n6. Duration");
        Duration duration = Duration.between(
            LocalTime.of(9, 0),
            LocalTime.of(12, 30)
        );

        System.out.println("Hours: " + duration.toHours());
        System.out.println("Minutes: " + duration.toMinutes());
        System.out.println("Seconds: " + duration.getSeconds());

        System.out.println("\n7. ZonedDateTime");
        ZoneId india = ZoneId.of("Asia/Kolkata");
        ZoneId london = ZoneId.of("Europe/London");

        ZonedDateTime indiaTime = ZonedDateTime.now(india);
        System.out.println("India time: " + indiaTime);
        System.out.println("London time: " +
            indiaTime.withZoneSameInstant(london));
        System.out.println("Zone: " + indiaTime.getZone());
        System.out.println("Offset: " + indiaTime.getOffset());

        System.out.println("\n8. Instant");
        Instant instant = Instant.now();
        System.out.println("Current instant: " + instant);
        System.out.println("After 60 seconds: " + instant.plusSeconds(60));
        System.out.println("Epoch seconds: " + instant.getEpochSecond());
    }
}

