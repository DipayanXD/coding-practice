public class RaggedArray {
    public static void main(String[] args) {
        int[][] rooms = {
            {101, 102, 103},
            {201, 202},
            {301, 302, 303, 304}
        };
        String[] floors = {"Ground Floor", "1st Floor", "2nd Floor"};

        for (int i = 0; i < rooms.length; i++) {
            System.out.print(floors[i] + ": ");
            for (int room : rooms[i]) System.out.print(room + " ");
            System.out.println();
        }
    }
}
