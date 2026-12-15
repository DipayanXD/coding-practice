import java.util.Scanner;

class StandardDev {
    private int n;
    private int a[];

    void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        a = new int[n];

        System.out.println("Enter numbers:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sc.close();
    }

    double calculate() {
        double sum = 0, mean, variance = 0;

        for (int i = 0; i < n; i++)
            sum += a[i];

        mean = sum / n;

        for (int i = 0; i < n; i++)
            variance += Math.pow(a[i] - mean, 2);

        return Math.sqrt(variance / n);
    }

    public static void main(String args[]) {
        StandardDev obj = new StandardDev();

        obj.input();

        System.out.println("Standard Deviation = " + obj.calculate());
    }
}