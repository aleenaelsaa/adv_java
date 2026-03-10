import java.rmi.*;
import java.rmi.server.*;

public class StudentServiceImpl extends UnicastRemoteObject
        implements StudentService {

    StudentServiceImpl() throws RemoteException {}

    public String getDetails() {
        return "Student Details Retrieved from Server";
    }
}