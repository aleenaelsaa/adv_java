import java.rmi.*;

public class RMIClient {
    public static void main(String[] args) {
        try {
            StudentService s =
                (StudentService) Naming.lookup("rmi://localhost/StudentService");

            System.out.println(s.getDetails());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}