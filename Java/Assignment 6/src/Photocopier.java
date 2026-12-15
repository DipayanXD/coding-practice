interface Printer {
    void printDocument(String text);
}

interface Scanner {
    String scanDocument();
}

public class Photocopier implements Printer, Scanner {
    public String scanDocument() { return "This is the scanned document."; }
    public void printDocument(String text) { System.out.println("Printing: " + text); }

    public static void main(String[] args) {
        Photocopier p = new Photocopier();
        System.out.println("Scanning Document...");
        String text = p.scanDocument();
        p.printDocument(text);
    }
}
