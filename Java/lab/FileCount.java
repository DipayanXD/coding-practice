import java.io.*;

class FileCount {
    public static void main(String args[]) {
        int lines = 0, words = 0;

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("sample.txt"));

            String s;

            while ((s = br.readLine()) != null) {
                lines++;

                String w[] = s.trim().split("\\s+");

                if (!s.trim().isEmpty())
                    words += w.length;
            }

            br.close();

            System.out.println("Total Lines: " + lines);
            System.out.println("Total Words: " + words);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("File reading error.");
        }
    }
}