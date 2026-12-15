import java.util.Arrays;

public class ReverseArrayDemo {
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        int[] reversed = reverseArray(original);

        System.out.println("Original Array: " + Arrays.toString(original));
        System.out.println("Reversed Array: " + Arrays.toString(reversed));
    }
}
