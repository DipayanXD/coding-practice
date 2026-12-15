interface Restaurant {
    void prepareFood(String dish);
}

interface CloudKitchen extends Restaurant {
    void packForDelivery();
    void assignRider();
}

public class GhostKitchenHub implements CloudKitchen {
    public void prepareFood(String dish) { System.out.println("Preparing " + dish); }
    public void packForDelivery() { System.out.println("Packing food for delivery."); }
    public void assignRider() { System.out.println("Delivery rider assigned."); }

    public static void main(String[] args) {
        GhostKitchenHub k = new GhostKitchenHub();
        k.prepareFood("Pizza");
        k.packForDelivery();
        k.assignRider();
    }
}
