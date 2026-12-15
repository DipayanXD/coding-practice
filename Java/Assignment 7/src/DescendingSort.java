import java.util.Arrays;

public class DescendingSort {
    public static void main(String[] args) {
        int[] a = {10, 40, 20, 50, 30};

        for (int i = 0; i < a.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < a.length; j++)
                if (a[j] > a[max]) max = j;

            int temp = a[i];
            a[i] = a[max];
            a[max] = temp;
        }
        System.out.println(Arrays.toString(a));
    }
}
