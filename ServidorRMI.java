import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

// Cria o registro RMI, instancia e publica o objeto remoto.

//Cria e registra o objeto remoto no Registry (CalculadoraService).
//Fica aguardando chamadas dos clientes.

public class ServidorRMI {
    public static void main(String[] args) {
        try {
            // 1. Cria uma instância da implementação
            CalculadoraInterface calc = new CalculadoraImpl();

            // 2. Inicia o RMI Registry na porta 1099 (padrão)
            LocateRegistry.createRegistry(1099);

            // 3. Registra o objeto com um nome público
            // O cliente usará "rmi://localhost/CalculadoraService" para encontrá-lo
            Naming.rebind("//localhost/CalculadoraService", calc);

            System.out.println(">>> Servidor da Calculadora RMI pronto.");

        } catch (Exception e) {
            System.err.println("Erro no Servidor RMI: " + e.toString());
            e.printStackTrace();
        }
    }
}