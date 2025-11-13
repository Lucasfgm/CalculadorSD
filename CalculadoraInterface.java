import java.rmi.Remote;
import java.rmi.RemoteException;

// 1. A interface deve estender java.rmi.Remote
public interface CalculadoraInterface extends Remote {
    // 2. Cada método que pode ser chamado remotamente
    //    deve declarar que pode lançar uma RemoteException
    
    public int somar(int a, int b) throws RemoteException;
    
    public int subtrair(int a, int b) throws RemoteException;
    
    public int multiplicar(int a, int b) throws RemoteException;
    
    public double dividir(double a, double b) throws RemoteException;
}