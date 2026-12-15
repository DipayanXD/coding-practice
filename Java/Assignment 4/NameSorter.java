public class NameSorter {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No names provided to sort.");
            return;
        }

        for (int i = 0; i < args.length - 1; i++) {
            for (int j = 0; j < args.length - 1 - i; j++) {
                if (args[j].compareTo(args[j + 1]) > 0) {
                    String temp = args[j];
                    args[j] = args[j + 1];
                    args[j + 1] = temp;
                }
            }
        }

        for (String name : args)
            System.out.println(name);
    }
}
