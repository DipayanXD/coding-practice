public class GhostKitchenHub implements CloudKitchen {
    @Override
    public void prepareFood(String dish) {
        System.out.println("Preparing " + dish + "...");
    }

    @Override
    public void packForDelivery() {
        System.out.println("Packing the order securely for delivery...");
    }

    @Override
    public void assignRider() {
        System.out.println("Delivery rider assigned. Order handed over.");
    }
}
