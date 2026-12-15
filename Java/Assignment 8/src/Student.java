import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int roll;
    String name;
    transient String password;
    static String college = "MAKAUT";

    public Student(int roll, String name, String password) {
        this.roll = roll;
        this.name = name;
        this.password = password;
    }
}
