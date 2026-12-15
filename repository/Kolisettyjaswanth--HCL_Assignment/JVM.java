public class JVM {
    public static void main(String[] args) {
        System.out.println("java ver:" + System.getProperty("java.version"));
        System.out.println("jvn name:" + System.getProperty("java.vm.name"));
        System.out.println("cpu cores:" + Runtime.getRuntime().availableProcessors());
    }
}
