public class CloudKitchenDemo {
    public static void main(String[] args) {
        CloudKitchen kitchen = new GhostKitchenHub();
        String dish = "Paneer Biryani";

        System.out.println("===== Online Food Order Lifecycle =====");
        kitchen.prepareFood(dish);
        kitchen.packForDelivery();
        kitchen.assignRider();
    }
}
