import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// O servido implementa as operações.

// 1. A implementação estende UnicastRemoteObject
// 2. Ela implementa a interface
public class CalculadoraImpl extends UnicastRemoteObject implements CalculadoraInterface {

    // 3. O construtor deve lançar RemoteException
    public CalculadoraImpl() throws RemoteException {
        super(); // Chama o construtor de UnicastRemoteObject
    }

    // 4. Implementação real dos métodos
    @Override
    public int somar(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recebido pedido de soma: " + a + " + " + b);
        return a + b;
    }

    @Override
    public int subtrair(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recebido pedido de subtração: " + a + " - " + b);
        return a - b;
    }

    @Override
    public int multiplicar(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recebido pedido de multiplicação: " + a + " * " + b);
        return a * b;
    }

    @Override
    public double dividir(double a, double b) throws RemoteException {
        System.out.println("Servidor: Recebido pedido de divisão: " + a + " / " + b);
        if (b == 0) {
            throw new RemoteException("Divisão por zero não permitida!");
        }
        return a / b;
    }
}