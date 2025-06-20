import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        //TODO:  Conhecer e importar a Classe Scanner
        
        //Exibir as mensagens para o nosso usuário
        
        //Exibir as mensagem conta criada
        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor, digite o número da Conta:");
        String numero = scanner.nextLine();
        
        System.out.println("Por favor, digite o número da Agência:");
        String agencia = scanner.nextLine();
        
        System.out.println("Por Favor, Nome do Cliente:");
        String nome = scanner.nextLine();
        
        System.out.println("Por Favor, Digite o Saldo:");
        double saldo = scanner.nextDouble();
        
        System.out.println("Olá " + nome + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo R$" + saldo + " já está disponível para saque.");

        scanner.close();
    }
}
