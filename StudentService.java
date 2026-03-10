import java.rmi.*;

public interface StudentService extends Remote {
    String getDetails() throws RemoteException;
}