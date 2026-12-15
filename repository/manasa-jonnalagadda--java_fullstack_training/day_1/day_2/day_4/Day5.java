public class Day5 {
    public static void main(String[] args) throws InterruptedException {
        Thread sideDish = new Thread(
            () -> System.out.println("Side dish is ready"),
            "Side-dish"
        );
        Thread mainDish = new Thread(
            () -> System.out.println("Main dish is ready"),
            "Main-dish"
        );
        Thread table = new Thread(
            () -> System.out.println("Table is set"),
            "Table"
        );

        sideDish.start();
        mainDish.start();
        table.start();

        sideDish.join();
        mainDish.join();
        table.join();

        System.out.println("Dinner is ready");
    }
}
