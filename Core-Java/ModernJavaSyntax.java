public class ModernJavaSyntax {
    public static void main(String[] args) {
        var shipment = new Shipment("S-502", new InTransit());
        System.out.println(statusMessage(shipment));
        System.out.println("Delivery estimate: " + estimateDays(shipment.state()));
    }

    private static String statusMessage(Shipment shipment) {
        Object rawState = shipment.state();
        if (rawState instanceof ShipmentState state) {
            return shipment.trackingCode() + " is " + state.label();
        }
        return "Shipment status is unavailable.";
    }

    private static int estimateDays(ShipmentState state) {
        return switch (state) {
            case Created created -> 5;
            case InTransit inTransit -> 2;
            case Delivered delivered -> 0;
        };
    }

    private sealed interface ShipmentState
            permits Created, InTransit, Delivered {
        String label();
    }

    private record Created() implements ShipmentState {
        @Override
        public String label() {
            return "created";
        }
    }

    private record InTransit() implements ShipmentState {
        @Override
        public String label() {
            return "in transit";
        }
    }

    private record Delivered() implements ShipmentState {
        @Override
        public String label() {
            return "delivered";
        }
    }

    private record Shipment(String trackingCode, ShipmentState state) {
    }
}
