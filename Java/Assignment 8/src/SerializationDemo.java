import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {
    public static void main(String[] args) {
        String filename = "student.ser";
        Student original = new Student(101, "Riya Sen", "secret@123");

        System.out.println("--- Before Serialization ---");
        System.out.println("Roll     : " + original.roll);
        System.out.println("Name     : " + original.name);
        System.out.println("Password : " + original.password);
        System.out.println("College  : " + Student.college);

        // Serialize the Student object
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(original);
            System.out.println("\nStudent object serialized to " + filename);
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        // Modify static field to verify static fields are not restored from the object stream
        Student.college = "MAKAUT (Updated in JVM)";

        // Deserialize the Student object
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Student restored = (Student) ois.readObject();
            System.out.println("\n--- After Deserialization ---");
            System.out.println("Roll     : " + restored.roll);
            System.out.println("Name     : " + restored.name);
            System.out.println("Password : " + restored.password + " (transient field is not saved)");
            System.out.println("College  : " + Student.college + " (static belongs to class, not object)");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}
