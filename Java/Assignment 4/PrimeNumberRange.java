public class PrimeNumberRange {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Please provide exactly two bounds.");
            return;
        }

        try {
            int low = Integer.parseInt(args[0]);
            int high = Integer.parseInt(args[1]);

            if (low > high) {
                int temp = low;
                low = high;
                high = temp;
            }

            for (long n = low; n <= high; n++)
                if (isPrime((int) n)) System.out.print(n + " ");
            System.out.println();
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid integers.");
        }
    }
}
