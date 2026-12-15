public class BinarySearch {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int target = 30, low = 0, high = a.length - 1, found = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == target) { found = mid; break; }
            else if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }

        if (found != -1) System.out.println("Element found at index: " + found);
        else System.out.println("Element not present.");
    }
}
