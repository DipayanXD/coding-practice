import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int roll;
    String name;
    transient String password;
    static String college = "MAKAUT";

    Student(int roll, String name, String password) {
        this.roll = roll;
        this.name = name;
        this.password = password;
    }
}

public class StudentSerialization {
    public static void main(String[] args) {
        Student s = new Student(101, "Riya", "12345");

        try {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
                out.writeObject(s);
            }

            Student.college = "Updated College";
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.ser"))) {
                Student obj = (Student) in.readObject();
                System.out.println("Roll: " + obj.roll);
                System.out.println("Name: " + obj.name);
                System.out.println("Password: " + obj.password);
                System.out.println("College: " + Student.college);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
