# 🎨 Diagrama da Arquitetura - Sistema de Conta Bancária

---

## 🏗️ Arquitetura Geral do Sistema

```
┌──────────────────────────────────────────────────────────────┐
│                      SISTEMA BANCÁRIO                        │
│                                                              │
│  ┌────────────────────────────────────────────────────────┐  │
│  │                    CAMADA DE USUÁRIO                   │  │
│  │                      (Main.java)                       │  │
│  │                                                        │  │
│  │  [Menu Interativo] → [Scanner] → [Switch Cases]        │  │
│  │                                                        │  │
│  └───────────────────────────┬────────────────────────────┘  │
│                              │                               │
│  ┌───────────────────────────┴────────────────────────────┐  │
│  │                    CAMADA DE NEGÓCIO                   │  │
│  │                                                        │  │
│  │  ┌─────────────────────────────────────────────────┐   │  │
│  │  │ ATM.java (Gerenciador de Operações)             │   │  │
│  │  │                                                 │   │  │
│  │  │  • getBalance()      - Consultar saldo          │   │  │
│  │  │  • getOverdraft()    - Consultar cheque         │   │  │
│  │  │  • getDeposit()      - Fazer depósito           │   │  │
│  │  │  • getPayBill()      - Pagar boleto             │   │  │
│  │  │  • isUsingOverdraft()- Verificar cheque         │   │  │
│  │  │                                                 │   │  │
│  │  │  Atributos:                                     │   │  │
│  │  │  - balance (saldo)                              │   │  │
│  │  │  - overdraft (limite)                           │   │  │
│  │  │  - usingOverdraft (flag)                        │   │  │
│  │  └─────────────────────────────────────────────────┘   │  │
│  │                                                        │  │
│  └───────────────────────────┬────────────────────────────┘  │
│                              │                               │
│  ┌───────────────────────────┴────────────────────────────┐  │
│  │                   CAMADA DE DADOS                      │  │
│  │                                                        │  │
│  │  ┌──────────────────────────────────────────────────┐  │  │  
│  │  │ Account.java (Modelo de Dados)                   │  │  │
│  │  │                                                  │  │  │
│  │  │  • name              - Nome do titular           │  │  │
│  │  │  • firstDeposit      - Depósito inicial          │  │  │
│  │  │                                                  │  │  │
│  │  │  • getName()                                     │  │  │
│  │  │  • setName()                                     │  │  │
│  │  │  • getFirstDeposit()                             │  │  │
│  │  │  • setFirstDeposit()                             │  │  │
│  │  └──────────────────────────────────────────────────┘  │  │
│  │                                                        │  │
│  └────────────────────────────────────────────────────────┘  │
│                                                              │
└──────────────────────────────────────────────────────────────┘
```

---

## 🔄 Fluxo de Dados entre Classes

```
    ┌─────────────────────────────────────────────────────┐
    │              USUÁRIO INICIA                         │
    │  Digite nome: "João"                                │
    │  Digite depósito: 1000.00                           │
    └──────────────────┬──────────────────────────────────┘
                       │
        ┌──────────────▼──────────────┐
        │   Account account = new     │
        │     Account();              │
        │   account.setName("João")   │
        │   account.setFirst          │
        │     Deposit(1000.00)        │
        └──────────────┬──────────────┘
                       │
        ┌──────────────▼──────────────────────┐
        │   atm = new ATM(account)            │
        │                                     │
        │   Inicializa:                       │
        │   - balance = 1000.00               │
        │   - overdraft = 500.00 (50%)        │
        │   - usingOverdraft = false          │
        └──────────────┬──────────────────────┘
                       │
        ┌──────────────▼──────────────┐
        │     MENU PRINCIPAL          │
        │   Opções 1-5 e 0            │
        │                             │
        │  [1] getBalance()           │
        │  [2] getOverdraft()         │
        │  [3] getDeposit(amount)     │
        │  [4] getPayBill(amount)     │
        │  [5] isUsingOverdraft()     │
        │  [0] Sair                   │
        └─────────────────────────────┘
```

---

## 💰 Fluxo de Cálculo - Pagamento com Cheque Especial

```
                    ┌───────────────┐
                    │ getPayBill()  │
                    │  (amount)     │
                    └────────┬──────┘
                             │
                    ┌────────▼────────┐
                    │ amount > balance│
                    └────┬─────────┬──┘
                         │ Não     │ Sim
                ┌────────▼─┐    ┌──▼──────────────┐
                │Paga norm-│    │amount <=        │
                │almente   │    │balance+overdraft│
                │          │    └──┬──────────┬───┘
                │ Deduz:   │       │Não    │Sim
                │ balance  │   ┌───▼──┐ ┌──▼──────────────────┐
                │-amount   │   │Nega- │ │Ativa cheque esp.    │
                │          │   │do    │ │                     │
                │Sucesso!◄─┘   │      │ │overdraftUsed =      │
                │              │      │ │amount - balance     │
                │          ┌───▼──┐   │ │                     │
                │          │Error │   │ │tax = overdraft *0.2 │
                │          │      │   │ │                     │
                │          └──────┘   │ │balance -= amount    │
                │                     │ │balance -= tax       │
                │                     │ │                     │
                │                     │ │Sucesso! ◄───────────┘
                │                     │ │
                │                     └─┘
```

---

## 📊 Máquina de Estados - Cheque Especial

```
                    ┌─────────────────────┐
                    │  CONTA SEM CHEQUE   │
                    │  balance >= 0       │
                    │  usingOverdraft=F   │
                    └──────────┬──────────┘
                               │
                   ┌───────────▼──────────────┐
                   │ Pagar boleto maior que   │
                   │ saldo e <= limite?       │
                   └──────────┬────────┬──────┘
                              │ Sim    │ Não
                         ┌────▼────┐   │
                         │ Ativa   │   │
                         │ Cheque  │   │
                         │ Especial│   │
                         └────┬────┘   │
                              │        │
        ┌─────────────────────▼────────▼────────┐
        │    CONTA USANDO CHEQUE ESPECIAL       │
        │    balance < 0                        │
        │    usingOverdraft = T                 │
        └───────────┬─────────┬─────────────────┘
                    │         │
                    │    Depositar?
                    │         │
         ┌──────────▼───┐     │
         │Deposita >=   │     │
         │   dívida?    │     │
         │  (saldo<0)   │     │
         │     │        │     │
         │  Sim│  Não   │     │
         │     ▼        │     │
         │  Quita      Paga   │
         │  Dívida    parcial │
         │     │        │     │
         └─────┼────────┼─────┘
               │        │
         ┌─────▼────────▼────────────┐
         │Desativa cheque se saldo   │
         │retorna a >= 0             │
         │                           │
         │Volta a: CONTA SEM CHEQUE◄─┘
         └───────────────────────────┘
```

---

## 🔢 Tabela de Fluxo - Cálculos de Cheque Especial

```
╔════════════╦═════════════════════════════════════════════════════════╗
║ Depósito   ║ Limite Cheque Especial                                  ║
║ Inicial    ║ (Calculado no Construtor)                               ║
╠════════════╬═════════════════════════════════════════════════════════╣
║ R$ 100.00  ║ R$ 50.00    (Fixo, pois ≤ R$ 500.00)                    ║
║ R$ 250.00  ║ R$ 50.00    (Fixo, pois ≤ R$ 500.00)                    ║
║ R$ 500.00  ║ R$ 50.00    (Fixo, pois ≤ R$ 500.00)                    ║
║ R$ 501.00  ║ R$ 250.50   (50% × R$ 501.00)                           ║
║ R$ 1000.00 ║ R$ 500.00   (50% × R$ 1000.00)                          ║
║ R$ 2000.00 ║ R$ 1000.00  (50% × R$ 2000.00)                          ║
║ R$ 5000.00 ║ R$ 2500.00  (50% × R$ 5000.00)                          ║
╚════════════╩═════════════════════════════════════════════════════════╝
```

---

## 🧮 Fórmulas de Cálculo

### Limite de Cheque Especial
```java
if (deposit <= 500.00) {
    overdraft = 50.00
} else {
    overdraft = deposit * 0.5  // 50%
}
```

### Valor Restante do Cheque
```java
if (balance >= 0) {
    remaining = overdraft           // Não usa cheque
} else {
    remaining = overdraft + balance // Usa cheque (balance é negativo)
}
```

### Taxa de Juros ao Usar Cheque
```java
overdraftUsed = amount - balance
tax = overdraftUsed * 0.2           // 20% de taxa
```

### Novo Saldo Após Pagamento com Cheque
```java
newBalance = balance - amount - tax
```

---

## 👨‍💻 Diagrama de Classes UML Simplificado

```
┌──────────────────────────────────────┐
│         Account                      │
├──────────────────────────────────────┤
│ - name: String                       │
│ - firstDeposit: double               │
├──────────────────────────────────────┤
│ + getName(): String                  │
│ + setName(String): void              │
│ + getFirstDeposit(): double          │
│ + setFirstDeposit(double): void      │
└──────────────┬───────────────────────┘
               │
               │ uses
               │
               ▼
┌──────────────────────────────────────┐
│         ATM                          │
├──────────────────────────────────────┤
│ - balance: double                    │
│ - overdraft: double                  │
│ - usingOverdraft: boolean            │
│ - account: Account                   │
├──────────────────────────────────────┤
│ + getBalance(): void                 │
│ + getOverdraft(): void               │
│ + getDeposit(double): void           │
│ + getPayBill(double): void           │
│ + isUsingOverdraft(): boolean        │
└──────────────┬───────────────────────┘
               │
               │ uses
               │
               ▼
┌──────────────────────────────────────┐
│         Main                         │
├──────────────────────────────────────┤
│ - scanner: Scanner                   │
│ - atm: ATM                           │
├──────────────────────────────────────┤
│ + main(String[]): void               │
│ + setDeposit(): void                 │
│ + setPayBill(): void                 │
│ + checkIfUsingOverdraft(): void      │
└──────────────────────────────────────┘
```

---

## 📱 Fluxo de Telas / Menu

```
┌─────────────────────────────────────┐
│  TELA 1: Boas-vindas                │
├─────────────────────────────────────┤
│                                     │
│ Bem-vindo!                          │
│                                     │
│ Digite seu nome:                    │
│ ▮ João Silva                       │
│                                     │
│ Digite seu depósito inicial:        │
│ ▮ 1000.00                          │
│                                     │
│ [Próxima]                           │
│                                     │
└─────────┬───────────────────────────┘
          │
          ▼
┌─────────────────────────────────────┐
│  TELA 2: Menu Principal             │
├─────────────────────────────────────┤
│                                     │
│ Bem-vindo, João Silva!              │
│                                     │
│ ===Escolha uma opção===             │
│ 1 - Consultar saldo                 │
│ 2 - Consultar cheque especial       │
│ 3 - Depositar dinheiro              │
│ 4 - Pagar boleto                    │
│ 5 - Verificar cheque especial       │
│ 0 - Sair                            │
│                                     │
│ Opção: ▮ 1                         │
│                                     │
└─────────┬───┬───┬───┬───────────────┘
          │   │   │   │
    ┌─────▼┐ ┌┴┐ ┌┴┐  │
    ▼      │ │2│ │3│  │
 [Saldo]   │ │░│ │░│  │
           │ │░│ │░│  │
   etc     │ │░│ │░│  │
           │ └─┘ └─┘  │
           └──────────┘
```

---

## 🔄 Ciclo de Vida da Aplicação

```
INÍCIO
   │
   ▼
┌─────────────────────────────┐
│ 1. Criar objeto Account     │
│    (sem dados ainda)        │
└────────────┬────────────────┘
             │
             ▼
┌─────────────────────────────┐
│ 2. Solicitar informações    │
│    • Nome                   │
│    • Depósito inicial       │
└────────────┬────────────────┘
             │
             ▼
┌─────────────────────────────┐
│ 3. Criar objeto ATM         │
│    • Inicializar balance    │
│    • Calcular overdraft     │
└────────────┬────────────────┘
             │
             ▼
┌─────────────────────────────┐
│ 4. Loop de Menu Infinito    │
│    • Exibir menu            │
│    • Ler opção              │
│    • Executar operação      │
└─────────┬──────────┬────────┘
          │          │
  ┌───────▼┐    ┌────▼──────┐
  │ Opção  │    │ Opção = 0 │
  │ 1-5    │    │ (Sair)    │
  └───┬────┘    └────┬──────┘
      │              │
      └──────┬───────┘
             │
             ▼
         ENCERRAMENTO
```

---

## 🎯 Pontos de Validação

```
Entrada do Usuário
    │
    ▼
┌─────────────────────────┐
│ Tipo: String / Double   │
│                         │
│ Scanner.nextLine() ✓    │
│ Scanner.nextDouble() ✓  │
│                         │
│ Sem validação adicional │
└────────┬────────────────┘
         │
         ▼
┌─────────────────────────┐
│ Lógica de Negócio       │
│                         │
│ ✓ Saldo suficiente?     │
│ ✓ Cheque disponível?    │
│ ✓ Valor válido?         │
│                         │
│ Validação interna       │
└────────┬────────────────┘
         │
         ▼
┌─────────────────────────┐
│ Output para Usuário     │
│                         │
│ • Mensagens de sucesso  │
│ • Valores atualizados   │
│ • Erros de negócio      │ 
│                         │ 
│ Formatado com 2 casas   │
│ decimais                │
└─────────────────────────┘
```

---

## 📂 Estrutura de Diretórios

```
SystemBankAccount/
│
├── src/
│   ├── Main.java           ← Ponto de entrada
│   ├── ATM.java            ← Lógica de negócio
│   └── Account.java        ← Modelo de dados
│
├── out/                    (Compilados)
│   ├── Main.class
│   ├── ATM.class
│   └── Account.class
│
├── .idea/                  (Configuração IntelliJ)
│
├── README.md               ← Guia rápido
├── DOCUMENTAÇÃO.md         ← Referência técnica
├── EXEMPLOS_E_TESTES.md    ← Casos e testes
├── INDEX.md                ← Índice de docs
├── ARQUITETURA.md          ← ESTE ARQUIVO
│
└── SystemBankAccount.iml   (Configuração Maven)
```

---

## 🔐 Integridade de Dados

```
Account (Imutável após criação)
  │
  ├─ name
  │   └─ Servidor como referência
  │
  └─ firstDeposit
      └─ Usado apenas para cálculo de cheque
         (Não muda após inicialização)

ATM (Mutable durante operações)
  │
  ├─ balance
  │   └─ Muda com cada depósito/pagamento
  │
  ├─ overdraft
  │   └─ Fixo (não muda)
  │
  └─ usingOverdraft
      └─ Muda conforme saldo
```

---

## ⚠️ Pontos Críticos do Sistema

```
┌──────────────────────────────────────────┐
│ 1. Inicialização do ATM                  │
│    - Balance = firstDeposit              │
│    - CRÍTICO: Depende de Account         │ 
│    - Erro: Account null = erro           │
└──────────────────────────────────────────┘

┌──────────────────────────────────────────┐
│ 2. Cálculo de Cheque Especial            │
│    - Se deposit <= 500: fixo 50          │
│    - Se deposit > 500: 50% deposit       │
│    - CRÍTICO: Cálculado única vez        │
│    - Erro: Risco de overflow em double   │
└──────────────────────────────────────────┘

┌──────────────────────────────────────────┐
│ 3. Saldo Negativo                        │
│    - Indica uso de cheque                │  
│    - CRÍTICO: Flag desativa auto         │
│    - Erro: Usuário não controla          │
└──────────────────────────────────────────┘

┌──────────────────────────────────────────┐
│ 4. Taxa de Juros                         │
│    - 20% sobre cheque usado              │
│    - CRÍTICO: Deduz do saldo             │
│    - Erro: Balance fica mais neg.        │
└──────────────────────────────────────────┘
```

---

## 🔗 Relacionamentos entre Métodos

```
Main.main()
    │
    ├── Account.setName()
    ├── Account.setFirstDeposit()
    │
    ├── ATM.__init__()
    │   ├── Account.getFirstDeposit()
    │   └── Calcula overdraft
    │
    └── Loop Menu
        │
        ├── [1] ATM.getBalance()
        │
        ├── [2] ATM.getOverdraft()
        │
        ├── [3] Main.setDeposit()
        │   └── ATM.getDeposit(amount)
        │       └── Atualiza balance
        │
        ├── [4] Main.setPayBill()
        │   └── ATM.getPayBill(amount)
        │       ├── Valida saldo
        │       ├── Calcula cheque
        │       ├── Aplica taxa
        │       └── Atualiza balance
        │
        └── [5] Main.checkIfUsingOverdraft()
            └── ATM.isUsingOverdraft()
                └── Retorna flag
```

---

<div align="center">

### Documentação de Arquitetura Completa ✅

**Versão**: 1.0 | **Data**: Maio 2026

**Para mais informações, consulte os outros documentos**

</div>

