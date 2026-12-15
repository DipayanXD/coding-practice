public class FlyingCarDemo {
    public static void main(String[] args) {
        AeroCar aeroCar = new AeroCar("Delhi");

        System.out.println("===== Flying Car Trip =====");
        aeroCar.startEngine();
        System.out.println("Fuel type: " + aeroCar.fuelType());
        aeroCar.setGPSDestination();
        aeroCar.takeOff();
        aeroCar.land();
    }
}
