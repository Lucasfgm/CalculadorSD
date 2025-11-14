import java.rmi.Naming;

//Conecta no Registry com Naming.lookup().
//Invoca os métodos remotos como se fosse um objeto local.
//Recebe o resultado calculado pelo servidor.

public class ClienteRMI {
    public static void main(String[] args) {
        try {
            // 1. Procura o objeto remoto no Registry usando o nome
            String url = "//localhost/CalculadoraService";
            CalculadoraInterface calc = (CalculadoraInterface) Naming.lookup(url);

            // 2. Chama os métodos remotamente
            System.out.println("Cliente: Chamando metodos remotos...");
            
            int resultadoSoma = calc.somar(20, 10);
            System.out.println("Soma (20 + 10): " + resultadoSoma);
            
            int resultadoSub = calc.subtrair(20, 10);
            System.out.println("Subtracao (20 - 10): " + resultadoSub);
            
            int resultadoMult = calc.multiplicar(5, 4);
            System.out.println("Multiplicacao (5 * 4): " + resultadoMult);
            
            double resultadoDiv = calc.dividir(20, 4);
            System.out.println("Divisao (20 / 4): " + resultadoDiv);
            
            // Exemplo de exceção
            // calc.dividir(10, 0); trata divisão por 0 
        } catch (Exception e) {
            System.err.println("Erro no Cliente RMI: " + e.toString());
            e.printStackTrace();
        }
    }
}