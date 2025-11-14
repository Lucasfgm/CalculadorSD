import java.rmi.Remote;
import java.rmi.RemoteException;


//Define os métodos que podem ser chamados remotamente.
//Cada método lança RemoteException


public interface CalculadoraInterface extends Remote {
    // Cada método que pode ser chamado remotamente
    // deve declarar que pode lançar uma RemoteException
    
    public int somar(int a, int b) throws RemoteException;
    
    public int subtrair(int a, int b) throws RemoteException;
    
    public int multiplicar(int a, int b) throws RemoteException;
    
    public double dividir(double a, double b) throws RemoteException;
}