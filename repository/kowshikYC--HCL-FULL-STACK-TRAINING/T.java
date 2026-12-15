public class T {
    public static void main(String[] args) {
        Greet greet=new Greet();
        greet.printWelcome("Kowshik");
    }
}
class Greet{
    public void printWelcome(String name) {
        System.out.println("Welcome "+name);
    }
}

