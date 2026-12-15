public class AppliancePolymorphismDemo {
    public static void main(String[] args) {
        Appliance[] appliances = {
                new SmartTelevision("Living room", 120),
                new Heater("Study", 800)
        };

        for (Appliance appliance : appliances) {
            appliance.turnOn();
            System.out.println(appliance.describe());
            if (appliance instanceof NetworkConnectable) {
                ((NetworkConnectable) appliance).connect("Home Wi-Fi");
            }
        }
    }

    private interface NetworkConnectable {
        void connect(String networkName);
    }

    private abstract static class Appliance {
        private final String location;

        private Appliance(String location) {
            this.location = location;
        }

        public abstract void turnOn();

        public String describe() {
            return getClass().getSimpleName() + " in " + location;
        }

        public String describe(String label) {
            return label + ": " + describe();
        }
    }

    private static final class SmartTelevision extends Appliance
            implements NetworkConnectable {
        private final int screenSize;

        private SmartTelevision(String location, int screenSize) {
            super(location);
            this.screenSize = screenSize;
        }

        @Override
        public void turnOn() {
            System.out.println("Television starting (" + screenSize + " inches).");
        }

        @Override
        public void connect(String networkName) {
            System.out.println("Connected to " + networkName);
        }
    }

    private static final class Heater extends Appliance {
        private final int wattage;

        private Heater(String location, int wattage) {
            super(location);
            this.wattage = wattage;
        }

        @Override
        public void turnOn() {
            System.out.println("Heater warming at " + wattage + " watts.");
        }
    }
}
