/**
 * Classe que gerencia operações de caixa eletrônico (ATM).
 *
 * Responsabilidades:
 * - Gerenciar saldo da conta
 * - Controlar limite de cheque especial
 * - Processar depósitos e pagamentos
 * - Aplicar taxa de juros ao usar cheque especial
 *
 * Cálculo do Limite de Cheque Especial:
 * - Se depósito ≤ R$ 500,00: limite = R$ 50,00
 * - Se depósito > R$ 500,00: limite = 50% do depósito
 *
 * @author JottaRafa
 * @version 1.0
 */
public class ATM {

    /** Limite de cheque especial disponível (fixo, não muda) */
    private final double overdraft;

    /** Saldo atual da conta (pode ser negativo se usando cheque especial) */
    private double balance;

    /** Indica se a conta está usando cheque especial (saldo < 0) */
    private boolean usingOverdraft;

    /**
     * Construtor do ATM.
     * Inicializa o saldo com o depósito inicial e calcula o limite de cheque especial.
     *
     * @param account Objeto Account contendo dados da conta
     */
    public ATM(Account account) {
        this.balance = account.getFirstDeposit();
        var deposit = account.getFirstDeposit();
        if (deposit <= 500.00)
            this.overdraft = 50.00;
        else {
            this.overdraft = deposit * 0.5;
        }
    }

    /**
     * Exibe o saldo atual da conta formatado com 2 casas decimais.
     *
     * Exemplo de saída:
     * "Seu saldo é de: R$ 1000.00"
     */
    public void getBalance() {
        System.out.println("Seu saldo é de: R$ " + String.format("%.2f", this.balance) + "\n");
    }

    /**
     * Exibe o limite total de cheque especial e o valor restante disponível.
     *
     * O valor restante é calculado como:
     * - Se não usa cheque (balance ≥ 0): restante = limite total
     * - Se usa cheque (balance < 0): restante = limite + balance (pois balance é negativo)
     *
     * Exemplo de saída:
     * "Seu limite de cheque especial é de: R$ 500.00. Valor restante: R$ 500.00"
     */
    public void getOverdraft() {
        double remaining = overdraft;
        if (balance < 0) {
            remaining += balance;
        }
        System.out.println("Seu limite de cheque especial é de: R$ " + String.format("%.2f", overdraft) + ". Valor restante: R$ " + String.format("%.2f", remaining) + "\n");
    }



    /**
     * Realiza um depósito na conta.
     *
     * Lógica:
     * 1. Se está usando cheque especial:
     *    - Usa o depósito para pagar a dívida
     *    - Se depósito for suficiente: quitação completa, cheque desativado
     *    - Se depósito for insuficiente: pagamento parcial
     * 2. Qualquer resto do depósito é adicionado ao saldo normal
     *
     * @param amount Valor a depositar (deve ser positivo)
     */
    public void getDeposit(double amount) {
        if (usingOverdraft) {
            double overdraftUsed = -balance;
            if (amount >= overdraftUsed) {
                this.balance += overdraftUsed;
                amount -= overdraftUsed;
                usingOverdraft = false;
            } else {
                this.balance += amount;
                return;
            }
        }
        this.balance += amount;
        System.out.println("Depósito realizado com sucesso. Valor depositado: R$ " + String.format("%.2f", amount) + "\n");
    }

    /**
     * Realiza o pagamento de um boleto.
     *
     * Lógica:
     * 1. Se amount ≤ balance:
     *    - Paga normalmente, deduzindo apenas do saldo
     * 2. Se balance < amount ≤ balance + overdraft:
     *    - Usa cheque especial
     *    - Calcula taxa de juros (20% sobre o valor utilizado do cheque)
     *    - Ativa flag de cheque especial
     * 3. Se amount > balance + overdraft:
     *    - Operação recusada por saldo insuficiente
     *
     * @param amount Valor do boleto a pagar
     */
    public void getPayBill(double amount) {
        if (amount > balance) {
            if (amount <= balance + overdraft) {
                usingOverdraft = true;
                double overdraftUsed = amount - balance;
                double overdraftRate = overdraftUsed * 0.2;
                this.balance -= amount;
                this.balance -= overdraftRate;
                System.out.println("Pagamento realizado usando cheque especial. Valor do cheque especial utilizado: R$ " + String.format("%.2f", overdraftUsed) + ". Taxa de juros aplicada: R$ " + String.format("%.2f", overdraftRate) + "\n");
            } else {
                System.out.println("Saldo insuficiente, pagamento não realizado.\n");
            }
        } else {
            this.balance -= amount;
            System.out.println("Pagamento realizado com sucesso. Valor pago: R$ " + String.format("%.2f", amount) + "\n");
        }
    }

    /**
     * Verifica se a conta está utilizando cheque especial.
     *
     * @return true se saldo é negativo (usando cheque), false caso contrário
     */
    public boolean isUsingOverdraft() {
        return usingOverdraft;
    }


}
