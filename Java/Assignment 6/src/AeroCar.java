public class AeroCar extends Vehicle implements Flyable, Navigable {
    private final String destination;

    public AeroCar(String destination) {
        this.destination = destination;
    }

    @Override
    public String fuelType() {
        return "Hybrid electric power";
    }

    @Override
    public void takeOff() {
        System.out.println("AeroCar is taking off...");
    }

    @Override
    public void land() {
        System.out.println("AeroCar has landed safely.");
    }

    @Override
    public void setGPSDestination() {
        System.out.println("GPS destination set to: " + destination);
    }
}
