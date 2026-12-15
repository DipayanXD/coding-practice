public class RaggedArrayBuilding {
    public static void main(String[] args) {
        int[][] building = new int[3][];
        building[0] = new int[3]; // Ground floor: 3 rooms
        building[1] = new int[2]; // 1st floor: 2 rooms
        building[2] = new int[4]; // 2nd floor: 4 rooms

        // Assign dummy room numbers (e.g., 101-103, 201-202, 301-304)
        for (int floor = 0; floor < building.length; floor++) {
            for (int room = 0; room < building[floor].length; room++) {
                building[floor][room] = (floor + 1) * 100 + (room + 1);
            }
        }

        String[] floorNames = {"Ground Floor", "1st Floor", "2nd Floor"};
        System.out.println("Building Room Structure:");
        for (int floor = 0; floor < building.length; floor++) {
            System.out.print(floorNames[floor] + " (" + building[floor].length + " rooms): ");
            for (int room = 0; room < building[floor].length; room++) {
                System.out.print(building[floor][room] + " ");
            }
            System.out.println();
        }
    }
}
