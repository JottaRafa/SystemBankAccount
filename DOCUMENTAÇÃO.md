# 📋 Documentação - Sistema de Conta Bancária

## 📌 Visão Geral
O **Sistema de Conta Bancária** é uma aplicação Java que simula um caixa eletrônico (ATM) com funcionalidades básicas de gerenciamento de conta bancária, incluindo consulta de saldo, depósitos, pagamentos de boletos e controle de cheque especial com taxa de juros.

---

## 🏗️ Arquitetura do Projeto

### Estrutura de Pastas
```
SystemBankAccount/
├── src/
│   ├── Main.java          # Classe principal com menu interativo
│   ├── Account.java       # Classe que representa a conta bancária
│   └── ATM.java           # Classe que gerencia operações do caixa
├── SystemBankAccount.iml  # Arquivo de configuração do IntelliJ
└── DOCUMENTAÇÃO.md        # Este arquivo
```

---

## 📚 Descrição das Classes

### 1️⃣ Classe `Account`
**Propósito**: Representa a conta bancária do usuário.

**Atributos Privados**:
- `String name` - Nome do titular da conta
- `double firstDeposit` - Valor do depósito inicial

**Métodos Públicos**:
| Método | Descrição |
|--------|-----------|
| `getName()` | Retorna o nome do titular |
| `setName(String name)` | Define o nome do titular |
| `getFirstDeposit()` | Retorna o valor do depósito inicial |
| `setFirstDeposit(double firstDeposit)` | Define o valor do depósito inicial |

**Exemplo de Uso**:
```java
Account account = new Account();
account.setName("João Silva");
account.setFirstDeposit(1000.00);
System.out.println(account.getName()); // Saída: João Silva
```

---

### 2️⃣ Classe `ATM`
**Propósito**: Gerencia todas as operações bancárias (saldo, depósitos, pagamentos, cheque especial).

**Atributos Privados**:
- `double overdraft` - Limite de cheque especial disponível
- `double balance` - Saldo atual da conta
- `boolean usingOverdraft` - Indica se está usando cheque especial
- `Account account` - Referência à conta bancária

**Construtor**:
```java
public ATM(Account account)
```
- Inicializa o saldo com o depósito inicial
- Calcula automaticamente o limite de cheque especial:
  - Se depósito ≤ R$ 500,00 → limite = R$ 50,00
  - Se depósito > R$ 500,00 → limite = 50% do depósito

**Métodos Públicos**:

#### `getBalance()`
Exibe o saldo atual da conta.
```java
atm.getBalance();
// Saída: Seu saldo é de: R$ 1000.00
```

#### `getOverdraft()`
Exibe o limite total de cheque especial e o valor restante disponível.
```java
atm.getOverdraft();
// Saída: Seu limite de cheque especial é de: R$ 500.00. Valor restante: R$ 500.00
```
- Se `balance < 0` (usando cheque): calcula `restante = limite + balance`
- Se `balance ≥ 0` (sem cheque): `restante = limite`

#### `getDeposit(double amount)`
Realiza um depósito na conta.

**Lógica**:
- Se está usando cheque especial: usa primeiro o depósito para pagar a dívida
- Saldo restante é adicionado normalmente
- Se a dívida for quitada, `usingOverdraft` volta a `false`

**Exemplo**:
```java
atm.getDeposit(150.00);
// Saída: Depósito realizado com sucesso. Valor depositado: R$ 150.00
```

#### `getPayBill(double amount)`
Realiza o pagamento de um boleto.

**Lógica**:
1. Se `amount ≤ balance` → Paga normalmente, deduzindo apenas do saldo
2. Se `balance < amount ≤ balance + overdraft` → Usa cheque especial:
   - Marca `usingOverdraft = true`
   - Calcula valor utilizado do cheque: `overdraftUsed = amount - balance`
   - Calcula taxa de juros: `tax = overdraftUsed × 20%`
   - Deduz o valor total (boleto + taxa) do saldo
3. Se `amount > balance + overdraft` → Operação recusada (saldo insuficiente)

**Exemplos**:
```java
// Pagamento sem cheque
atm.getPayBill(200.00);
// Saída: Pagamento realizado com sucesso. Valor pago: R$ 200.00

// Pagamento com cheque
atm.getPayBill(1200.00); // Com saldo de R$ 1000.00
// Saída: Pagamento realizado usando cheque especial. 
//        Valor do cheque especial utilizado: R$ 200.00. 
//        Taxa de juros aplicada: R$ 40.00
```

#### `isUsingOverdraft()`
Retorna se a conta está utilizando cheque especial.
```java
boolean using = atm.isUsingOverdraft();
```

---

### 3️⃣ Classe `Main`
**Propósito**: Interface principal com o usuário, gerenciando o menu interativo.

**Atributos Estáticos**:
- `Scanner scanner` - Objeto para ler entrada do usuário
- `ATM atm` - Instância do caixa eletrônico

**Método Principal**:
```java
public static void main(String[] args)
```

**Fluxo de Execução**:
1. Solicita nome do usuário
2. Solicita depósito inicial
3. Inicializa a conta e o ATM
4. Exibe menu repetidamente até o usuário sair

**Menu de Opções**:
```
===Escolha uma das opções===
1 - Consultar saldo
2 - Consultar cheque especial
3 - Depositar dinheiro
4 - Pagar boleto
5 - Verificar se a conta está usando cheque especial
0 - Sair
```

**Métodos Auxiliares**:

#### `setDeposit()`
Solicita valor de depósito e envia para o ATM.

#### `setPayBill()`
Solicita valor do boleto e envia para o ATM.

#### `checkIfUsingOverdraft()`
Verifica e informa se está usando cheque especial.

---

## 📊 Fluxo de Operações

### Exemplo Completo de Uso:

```
1. Usuário inicia o programa
   → Nome: "Maria Silva"
   → Depósito inicial: R$ 1000.00

2. Consultar saldo
   → Seu saldo é de: R$ 1000.00

3. Consultar cheque especial
   → Seu limite de cheque especial é de: R$ 500.00. Valor restante: R$ 500.00

4. Pagar boleto de R$ 800.00
   → Pagamento realizado com sucesso. Valor pago: R$ 800.00
   → Novo saldo: R$ 200.00

5. Pagar boleto de R$ 300.00 (usando cheque)
   → Pagamento realizado usando cheque especial. 
   → Valor do cheque especial utilizado: R$ 100.00. 
   → Taxa de juros aplicada: R$ 20.00
   → Novo saldo: R$ -120.00

6. Consultar cheque especial
   → Seu limite de cheque especial é de: R$ 500.00. Valor restante: R$ 380.00

7. Depositar R$ 200.00
   → Depósito realizado com sucesso. Valor depositado: R$ 120.00
   → (R$ 120 para pagar cheque, R$ 80 para saldo)
   → Novo saldo: R$ 80.00
   → Cheque especial: ainda usando (saldo negativo)

8. Sair
   → Obrigado por usar o nosso sistema, até mais!
```

---

## 🔢 Regras de Cálculo

### Limite de Cheque Especial
```
Se depósito ≤ R$ 500,00:
  limite = R$ 50,00

Se depósito > R$ 500,00:
  limite = depósito × 0,5
```

### Taxa de Juros (Cheque Especial)
```
taxa = valor_utilizado × 0,20 (20%)
```

### Depósito com Cheque Especial Ativo
```
Se tem dívida (balance < 0):
  - Primeiro: paga a dívida com o depósito
  - Depois: adiciona o restante ao saldo
  - Quitada a dívida: desativa cheque especial
```

---

## 💡 Detalhes Técnicos

### Formatação de Valores
Todos os valores monetários são exibidos com **2 casas decimais** usando `String.format("%.2f", valor)`.

### Tipo de Dados
- Valores monetários: `double`
- Nome: `String`
- Estados: `boolean`

### Validações
- Saldo insuficiente: verifica se `amount > balance + overdraft`
- Cheque especial: ativado apenas quando necessário
- Entrada do usuário: inteiros para opções, doubles para valores

---

## 🚀 Como Executar

1. Compile o projeto:
```bash
javac src/*.java
```

2. Execute o programa:
```bash
java -cp src Main
```

3. Siga as instruções na tela.

---

## 📝 Notas Importantes

✅ **Funcionalidades Implementadas**:
- ✓ Consulta de saldo
- ✓ Consulta de cheque especial com saldo restante
- ✓ Depósito de dinheiro
- ✓ Pagamento de boletos
- ✓ Controle automático de cheque especial
- ✓ Taxa de juros (20% ao usar cheque)
- ✓ Formatação monetária com 2 casas decimais
- ✓ Menu interativo

⚠️ **Limitações**:
- Não persiste dados (reinicia ao fechar)
- Sem validação de entradas inválidas
- Sem histórico de transações

---

## 📧 Informações do Projeto

- **Instituição**: NTT DATA
- **Projeto**: Bootcamp | Sistema de Conta Bancária
- **Linguagem**: Java
- **Versão do Java**: Java 24
- **IDE Recomendada**: IntelliJ IDEA

---

**Documentação Criada**: Maio de 2026  
**Versão**: 1.0

