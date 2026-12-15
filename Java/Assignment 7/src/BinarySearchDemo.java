import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchDemo {
    public static void main(String[] args) {
        int[] arr = {12, 24, 35, 47, 59, 68, 74, 88, 95};
        Scanner sc = new Scanner(System.in);

        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.print("Enter target element to search: ");
        int target = sc.nextInt();

        int low = 0;
        int high = arr.length - 1;
        int foundIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                foundIndex = mid;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (foundIndex != -1) {
            System.out.println("Element " + target + " found at index: " + foundIndex);
        } else {
            System.out.println("Element " + target + " is not present in the array.");
        }
        sc.close();
    }
}
