import java.util.Scanner;

/**
 * Classe principal do Sistema de Conta Bancária.
 *
 * Responsabilidades:
 * - Gerenciar a interação com o usuário
 * - Exibir menu de operações
 * - Processar escolhas do usuário
 * - Chamar métodos apropriados do ATM
 *
 * Fluxo:
 * 1. Solicitar nome e depósito inicial
 * 2. Criar conta e inicializar ATM
 * 3. Exibir menu repetidamente até usuário sair
 *
 * @author JottaRafa
 * @version 1.0
 */
public class Main {

    /** Scanner estático para ler entradas do usuário */
    public final static Scanner scanner = new Scanner(System.in);

    /** Instância do ATM */
    private static ATM atm;

    /**
     * Método principal do programa.
     * Inicializa a conta e exibe o menu de operações.
     *
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        var option = -1;
        var account = new Account();

        System.out.println("Para iniciar, digite o seu nome: ");
        account.setName(scanner.nextLine());
        System.out.println("Digite o valor do seu depósito inicial: ");
        account.setFirstDeposit(scanner.nextDouble());

        atm = new ATM(account);

        System.out.println("Bem-vindo, " + account.getName() + "!\n");

        do {
        System.out.println("===Escolha uma das opções===");
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Consultar cheque especial");
        System.out.println("3 - Depositar dinheiro");
        System.out.println("4 - Pagar boleto");
        System.out.println("5 - Verificar se a conta está usando cheque especial");
        System.out.println("0 - Sair");
        option = scanner.nextInt();

        switch (option) {
            case 1:
                atm.getBalance();
                break;
            case 2:
                atm.getOverdraft();
                break;
            case 3:
                setDeposit();
                break;
            case 4:
                setPayBill();
                break;
            case 5:
                checkIfUsingOverdraft();
                break;
            case 0:
                System.out.println("Obrigado por usar o nosso sistema, até mais!");
                System.exit(0);
                break;
            default:
                System.out.println("Opção inválida, tente novamente.\n");
        }
    }while (true);
    }

    /**
     * Solicita o valor de depósito e realiza a operação.
     * Opção 3 do menu.
     */
    public static void setDeposit() {
        System.out.println("Digite o valor a ser depositado: ");
        double amount = scanner.nextDouble();
        atm.getDeposit(amount);
    }

    /**
     * Solicita o valor do boleto e realiza o pagamento.
     * Opção 4 do menu.
     */
    public static void setPayBill() {
        System.out.println("Digite o valor do boleto a ser pago: ");
        double amount = scanner.nextDouble();
        atm.getPayBill(amount);
    }

    /**
     * Verifica e informa se a conta está usando cheque especial.
     * Opção 5 do menu.
     */
    public static void checkIfUsingOverdraft() {
        if (atm.isUsingOverdraft()) {
            System.out.println("Sua conta está usando o cheque especial.\n");
        } else {
            System.out.println("Sua conta não está usando o cheque especial.\n");
        }
    }

}





