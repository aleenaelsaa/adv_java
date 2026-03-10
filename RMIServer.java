import java.rmi.*;

public class RMIServer {
    public static void main(String[] args) {
        try {
            StudentServiceImpl obj = new StudentServiceImpl();
            Naming.rebind("rmi://localhost/StudentService", obj);
            System.out.println("RMI Server Ready");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}