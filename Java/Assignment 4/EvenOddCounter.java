public class EvenOddCounter {
    public static void main(String[] args) {
        int even = 0, odd = 0;

        for (String x : args) {
            int n = Integer.parseInt(x);
            if (n % 2 == 0) even++;
            else odd++;
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }
}
