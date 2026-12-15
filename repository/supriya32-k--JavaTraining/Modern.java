public class Modern {

    record Student(int id, String name, double marks) {
        public String getDetails() {
            return id + " " + name + " " + marks;
        }
    }

    sealed interface Shape permits Circle, Rectangle {
        double area();
    }

    record Circle(double radius) implements Shape {
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    record Rectangle(double length, double width) implements Shape {
        public double area() {
            return length * width;
        }
    }

    public static String getMessage(String name) {
        return """
                Welcome to Modern Java
                Student Name: %s
                """.formatted(name);
    }

    public static String getDay(int day) {
        return switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Other day";
        };
    }

    public static String identify(Object obj) {
        return switch (obj) {
            case Integer n -> "Integer: " + n;
            case String s -> "String: " + s;
            case null -> "Null value";
            default -> "Unknown type";
        };
    }

    public static void main(String[] args) {
        var student = new Student(101, "Ravi", 85.5);
        System.out.println(student.getDetails());

        Shape shape = new Circle(5);
        System.out.println("Area: " + shape.area());

        System.out.println(getMessage(student.name()));
        System.out.println("Day: " + getDay(1));
        System.out.println(identify(100));
        System.out.println(identify("Java"));
    }
}