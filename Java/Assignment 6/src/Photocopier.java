public class Photocopier implements Printer, Scanner {
    @Override
    public String scanDocument() {
        System.out.println("Scanning the physical document...");
        return "This is the scanned text from the original document.";
    }

    @Override
    public void printDocument(String text) {
        System.out.println("Printing document:");
        System.out.println(text);
        System.out.println("Copy printed successfully.");
    }
}
