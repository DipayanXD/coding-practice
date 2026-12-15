public class PhotocopierDemo {
    public static void main(String[] args) {
        Photocopier photocopier = new Photocopier();
        String scannedText = photocopier.scanDocument();
        photocopier.printDocument(scannedText);
    }
}
