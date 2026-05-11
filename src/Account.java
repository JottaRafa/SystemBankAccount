/**
 * Classe que representa uma conta bancária.
 *
 * Responsabilidades:
 * - Armazenar informações do titular da conta (nome)
 * - Armazenar o valor do depósito inicial
 *
 * @author JottaRafa
 * @version 1.0
 */
public class Account {

    /** Nome do titular da conta */
    private String name;

    /** Valor do depósito inicial da conta */
    private double firstDeposit;

    /**
     * Construtor padrão (vazio) da classe Account.
     */
    public Account() {
    }

    /**
     * Obtém o nome do titular da conta.
     *
     * @return String Nome do titular
     */
    public String getName() {

        return name;
    }

    /**
     * Define o nome do titular da conta.
     *
     * @param name Nome do titular a ser definido
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtém o valor do depósito inicial da conta.
     *
     * @return double Valor do depósito inicial
     */
    public double getFirstDeposit() {
        return firstDeposit;
    }

    /**
     * Define o valor do depósito inicial da conta.
     * Este valor é usado para calcular o limite de cheque especial.
     *
     * @param firstDeposit Valor do depósito inicial (deve ser positivo)
     */
    public void setFirstDeposit(double firstDeposit) {
        this.firstDeposit = firstDeposit;
    }
}
