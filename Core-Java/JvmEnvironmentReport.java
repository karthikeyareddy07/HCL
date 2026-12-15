public class JvmEnvironmentReport {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Virtual machine: " + System.getProperty("java.vm.name"));
        System.out.println("Available processors: " + runtime.availableProcessors());
        System.out.println("Maximum heap bytes: " + runtime.maxMemory());
        System.out.println("Currently allocated heap bytes: " + runtime.totalMemory());
        System.out.println("Currently free heap bytes: " + runtime.freeMemory());
        System.out.println("The JDK compiler turns source code into bytecode for the JVM.");
    }
}
