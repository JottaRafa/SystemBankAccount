# 🏦 Sistema de Conta Bancária

> Sistema de caixa eletrônico (ATM) em Java com suporte a cheque especial e taxa de juros.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=java&logoColor=white)
![Project](https://img.shields.io/badge/Project-NTT%20DATA%20Bootcamp-blue)
![Status](https://img.shields.io/badge/Status-Concluído-green)

---

## 🎯 Funcionalidades

✅ **Consultar Saldo** - Visualize o saldo atual da sua conta  
✅ **Consultar Cheque Especial** - Veja limite total e valor restante disponível  
✅ **Fazer Depósitos** - Deposite dinheiro na conta  
✅ **Pagar Boletos** - Realize pagamentos com tarifação automática  
✅ **Cheque Especial** - Limite automático ao ultrapassar saldo (com taxa de 20%)  
✅ **Quitar Dívida** - Depósitos quitam dívida do cheque automaticamente  

---

## 🚀 Início Rápido

### Pré-requisitos
- ☕ Java 24 ou superior instalado
- 💻 Terminal ou IDE (IntelliJ IDEA, Eclipse, VS Code)

### Via Terminal (Windows)

```powershell
# 1. Navegue até a pasta do projeto
cd "C:\Users\Lockdown\IntelliJProjects\Bootcamps Dio\NTT DATA\SystemBankAccount"

# 2. Compile os arquivos
javac src/*.java

# 3. Execute o programa
java -cp src Main
```

### Via IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA
2. Clique com botão direito em `src/Main.java`
3. Selecione **"Run Main.main()"**
4. Use o console inferior para digitar as entradas

---

## 📖 Como Usar

### Menu Principal
```
===Escolha uma das opções===
1 - Consultar saldo
2 - Consultar cheque especial
3 - Depositar dinheiro
4 - Pagar boleto
5 - Verificar se a conta está usando cheque especial
0 - Sair
```

### Exemplo de Session
```
Para iniciar, digite o seu nome: 
João Silva
Digite o valor do seu depósito inicial: 
1000.00
Bem-vindo, João Silva!

===Escolha uma das opções===
1 - Consultar saldo
2 - Consultar cheque especial
3 - Depositar dinheiro
4 - Pagar boleto
5 - Verificar se a conta está usando cheque especial
0 - Sair
1
Seu saldo é de: R$ 1000.00
```

---

## 📚 Documentação Completa

Para documentação detalhada sobre classes, métodos e fluxos, consulte:

📄 **[DOCUMENTAÇÃO.md](./DOCUMENTAÇÃO.md)** - Referência completa do projeto  
🧪 **[EXEMPLOS_E_TESTES.md](./EXEMPLOS_E_TESTES.md)** - Casos de uso e exemplos práticos

---

## 🏗️ Estrutura do Projeto

```
SystemBankAccount/
├── src/
│   ├── Main.java           # Classe principal com menu
│   ├── Account.java        # Modelo de conta
│   ├── ATM.java            # Gerenciador de operações
├── DOCUMENTAÇÃO.md         # Documentação completa
├── EXEMPLOS_E_TESTES.md    # Exemplos e casos de teste
├── README.md               # Este arquivo
└── SystemBankAccount.iml   # Configuração IntelliJ
```

---

## 🔧 Classes Principais

### Account
Representa a conta do usuário com nome e depósito inicial.

```java
Account account = new Account();
account.setName("Maria");
account.setFirstDeposit(1000.00);
```

### ATM
Gerencia todas as operações da conta.

```java
ATM atm = new ATM(account);
atm.getBalance();           // Consulta saldo
atm.getDeposit(500.00);    // Faz depósito
atm.getPayBill(300.00);    // Paga boleto
```

### Main
Interface com o usuário através de menu interativo.

---

## 💰 Cálculo de Cheque Especial

O limite é calculado automaticamente baseado no depósito inicial:

```
Se depósito ≤ R$ 500,00:
  Limite = R$ 50,00

Se depósito > R$ 500,00:
  Limite = 50% do depósito
```

**Taxa de Juros**: 20% sobre o valor utilizado do cheque


### Exemplos

| Depósito | Limite |
|----------|--------|
| R$ 100.00 | R$ 50.00 |
| R$ 500.00 | R$ 50.00 |
| R$ 1000.00 | R$ 500.00 |
| R$ 2000.00 | R$ 1000.00 |

---

## 📋 Fluxo de Operações

### Pagamento com Cheque Especial

```
Saldo: R$ 1000.00
Limite: R$ 500.00

Pagar boleto de R$ 1200.00
    ↓
Saldo insuficiente?
    ↓ Sim
Usar cheque especial?
    ↓ Sim, é possível
Cheque utilizado: R$ 200.00
Taxa (20%): R$ 40.00
Novo saldo: -R$ 240.00 (R$ 1000 - R$ 1200 - R$ 40)
```

### Depósito com Cheque Especial Ativo

```
Saldo: -R$ 240.00 (usando cheque)

Depositar R$ 300.00
    ↓
Quita dívida? (usa R$ 240)
    ↓ Sim
Restante: R$ 60.00
Novo saldo: R$ 60.00
Cheque desativado
```

---

## ⚙️ Formatação de Valores

Todos os valores monetários são exibidos com **2 casas decimais**:

```
R$ 1000.00
R$ 50.00
R$ 100.50
```

---

## ❌ Tratamento de Erros

### Saldo Insuficiente
```
Pagamento: R$ 2000.00
Saldo: R$ 1000.00
Cheque: R$ 500.00
Total: R$ 1500.00

Resultado: ❌ Saldo insuficiente!
```

### Opção Inválida
```
Digite: 99
Resultado: ❌ Opção inválida, tente novamente.
```

---

## 🧪 Testando o Sistema

Para testar rapidamente:

```powershell
# 1. Compile
javac src/*.java

# 2. Execute
java -cp src Main

# 3. Teste algumas operações:
# - Digite nome: "Teste"
# - Depósito: "500"
# - Opção 1 (saldo)
# - Opção 2 (cheque)
# - Opção 4 (pagar 530)
# - Opção 1 (saldo)
```

Veja [EXEMPLOS_E_TESTES.md](./EXEMPLOS_E_TESTES.md) para casos de teste detalhados!

---

## 📝 Notas Importantes

⚠️ **Dados não persistem** - Ao fechar o programa, a conta é perdida  
⚠️ **Sem histórico** - Transações não são registradas  
⚠️ **Sem validação de entrada** - Entradas inválidas podem causar exceções  

---

## 🔐 Segurança

Este é um projeto educacional. Em produção, seria necessário:
- ✅ Autenticação e criptografia
- ✅ Persistência em banco de dados
- ✅ Validação robusta de entradas
- ✅ Logs de auditoria
- ✅ Proteção contra fraudes

---

## 📚 Referências

- [Java Documentation](https://docs.oracle.com/en/java/)
- [IntelliJ IDEA Guide](https://www.jetbrains.com/help/idea/)
- NTT DATA Bootcamp

---

## 📞 Suporte

Para dúvidas sobre o código, consulte:
- 📄 **DOCUMENTAÇÃO.md** - Referência técnica completa
- 🧪 **EXEMPLOS_E_TESTES.md** - Exemplos e testes
- 📂 **Código-fonte** - Todos os arquivos possuem comentários Javadoc

---

## 📅 Informações do Projeto

- **Desenvolvido em**: Maio 2026
- **Linguagem**: Java
- **Versão**: 1.0
- **IDE**: IntelliJ IDEA
- **Bootcamp**: NTT DATA

---

<div align="center">

**Made with ❤️ for NTT DATA Bootcamp**

</div>

