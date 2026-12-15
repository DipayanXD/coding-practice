abstract class Vehicle {
    void startEngine() { System.out.println("Engine Started."); }
    abstract void fuelType();
}

interface Flyable {
    void takeOff();
    void land();
}

interface Navigable {
    void setGPSDestination();
}

public class AeroCar extends Vehicle implements Flyable, Navigable {
    void fuelType() { System.out.println("Fuel Type: Electric."); }
    public void setGPSDestination() { System.out.println("GPS Destination: Delhi."); }
    public void takeOff() { System.out.println("Flying Car Taking Off."); }
    public void land() { System.out.println("Flying Car Landed."); }

    public static void main(String[] args) {
        AeroCar car = new AeroCar();
        car.startEngine();
        car.fuelType();
        car.setGPSDestination();
        car.takeOff();
        car.land();
    }
}
