import java.io.*;

public class StudentFileIO {
    public static void main(String[] args) {
        String[] students = {"Riya 85", "Amit 78", "Sana 91", "Ashok 68", "Niloy 92"};

        try {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("marks.txt"))) {
                for (String s : students) {
                    bw.write(s);
                    bw.newLine();
                }
            }

            try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"))) {
                String line;
                while ((line = br.readLine()) != null)
                    System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
