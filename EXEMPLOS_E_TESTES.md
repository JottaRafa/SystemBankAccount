# 🧪 Exemplos de Uso e Casos de Teste

## 📌 Como Executar o Sistema

### Via Terminal
```bash
cd "C:\Users\Lockdown\IntelliJProjects\Bootcamps Dio\NTT DATA\SystemBankAccount"
javac src/*.java
java -cp src Main
```

### Via IntelliJ IDEA
1. Clique com botão direito em `Main.java`
2. Selecione "Run Main.main()"
3. Use o console de entrada/saída

---

## 🔍 Caso 1: Operações Normais (Sem Cheque Especial)

### Entrada
```
Nome: João Silva
Depósito Inicial: 1000.00

Opção: 1 (Consultar saldo)
Opção: 2 (Consultar cheque)
Opção: 3 (Depositar 500.00)
Opção: 1 (Consultar saldo)
Opção: 4 (Pagar boleto 300.00)
Opção: 1 (Consultar saldo)
Opção: 0 (Sair)
```

### Saída Esperada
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

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 500.00. Valor restante: R$ 500.00

===Escolha uma das opções===
...
3
Digite o valor a ser depositado: 
500.00
Depósito realizado com sucesso. Valor depositado: R$ 500.00

===Escolha uma das opções===
...
1
Seu saldo é de: R$ 1500.00

===Escolha uma das opções===
...
4
Digite o valor do boleto a ser pago: 
300.00
Pagamento realizado com sucesso. Valor pago: R$ 300.00

===Escolha uma das opções===
...
1
Seu saldo é de: R$ 1200.00

===Escolha uma das opções===
...
0
Obrigado por usar o nosso sistema, até mais!
```

---

## 💳 Caso 2: Ativação de Cheque Especial

### Entrada
```
Nome: Maria Santos
Depósito Inicial: 500.00

Opção: 1 (Consultar saldo)
Opção: 2 (Consultar cheque)
Opção: 4 (Pagar boleto 600.00)
Opção: 1 (Consultar saldo)
Opção: 2 (Consultar cheque)
Opção: 5 (Verificar uso)
Opção: 0 (Sair)
```

### Saída Esperada
```
Para iniciar, digite o seu nome: 
Maria Santos
Digite o valor do seu depósito inicial: 
500.00
Bem-vindo, Maria Santos!

===Escolha uma das opções===
...
1
Seu saldo é de: R$ 500.00

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 50.00. Valor restante: R$ 50.00

===Escolha uma das opções===
...
4
Digite o valor do boleto a ser pago: 
550.00
Pagamento realizado usando cheque especial. Valor do cheque especial utilizado: R$ 50.00. Taxa de juros aplicada: R$ 10.00

===Escolha uma das opções===
...
1
Seu saldo é de: R$ -60.00

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 50.00. Valor restante: R$ -60.00

===Escolha uma das opções===
...
5
Sua conta está usando o cheque especial.

===Escolha uma das opções===
...
0
```

---

## 💰 Caso 3: Quitação de Dívida do Cheque Especial

### Contexto Anterior
- Saldo: -R$ 60.00
- Cheque especial ativo
- Limite: R$ 50.00
- Dívida: R$ 60.00

### Entrada
```
Opção: 3 (Depositar 200.00)
Opção: 1 (Consultar saldo)
Opção: 5 (Verificar uso)
Opção: 0 (Sair)
```

### Saída Esperada
```
===Escolha uma das opções===
...
3
Digite o valor a ser depositado: 
200.00
Depósito realizado com sucesso. Valor depositado: R$ 140.00

Explicação:
- R$ 60.00 usado para pagar a dívida
- R$ 200.00 adiciona ao saldo (R$ 200.00 - R$ 60.00 = R$ 140.00)
- Após: saldo = R$ 140.00

===Escolha uma das opções===
...
1
Seu saldo é de: R$ 140.00

===Escolha uma das opções===
...
5
Sua conta não está usando o cheque especial.

===Escolha uma das opções===
...
0
```

---

## ❌ Caso 4: Saldo Insuficiente

### Entrada
```
Nome: Carlos Oliveira
Depósito Inicial: 100.00

Opção: 1 (Consultar saldo)
Opção: 2 (Consultar cheque)
Opção: 4 (Pagar boleto 1000.00)
Opção: 0 (Sair)
```

### Saída Esperada
```
Para iniciar, digite o seu nome: 
Carlos Oliveira
Digite o valor do seu depósito inicial: 
100.00
Bem-vindo, Carlos Oliveira!

===Escolha uma das opções===
...
1
Seu saldo é de: R$ 100.00

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 50.00. Valor restante: R$ 50.00

===Escolha uma das opções===
...
4
Digite o valor do boleto a ser pago: 
1000.00
Saldo insuficiente, pagamento não realizado.

Explicação:
- Saldo: R$ 100.00
- Limite: R$ 50.00
- Total disponível: R$ 150.00
- Solicitado: R$ 1000.00 > R$ 150.00 ❌ RECUSADO

===Escolha uma das opções===
...
0
```

---

## 🧮 Caso 5: Depósito Inicial Grande (Cheque Especial Maior)

### Entrada
```
Nome: Ana Costa
Depósito Inicial: 2000.00

Opção: 2 (Consultar cheque)
Opção: 4 (Pagar boleto 2500.00)
Opção: 1 (Consultar saldo)
Opção: 2 (Consultar cheque)
Opção: 0 (Sair)
```

### Saída Esperada
```
Para iniciar, digite o seu nome: 
Ana Costa
Digite o valor do seu depósito inicial: 
2000.00
Bem-vindo, Ana Costa!

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 1000.00. Valor restante: R$ 1000.00

Explicação:
- Depósito: R$ 2000.00
- Como 2000 > 500: limite = 2000 × 0.5 = R$ 1000.00

===Escolha uma das opções===
...
4
Digite o valor do boleto a ser pago: 
2500.00
Pagamento realizado usando cheque especial. Valor do cheque especial utilizado: R$ 500.00. Taxa de juros aplicada: R$ 100.00

Cálculo:
- Saldo disponível: R$ 2000.00
- Necessário: R$ 2500.00
- Cheque usado: R$ 2500 - R$ 2000 = R$ 500.00
- Taxa: R$ 500 × 0.20 = R$ 100.00
- Novo saldo: R$ 2000 - R$ 2500 - R$ 100 = -R$ 600.00

===Escolha uma das opções===
...
1
Seu saldo é de: R$ -600.00

===Escolha uma das opções===
...
2
Seu limite de cheque especial é de: R$ 1000.00. Valor restante: R$ 400.00

Cálculo do restante:
- Limite: R$ 1000.00
- Saldo: -R$ 600.00 (negativo)
- Restante: R$ 1000.00 + (-R$ 600.00) = R$ 400.00

===Escolha uma das opções===
...
0
```

---

## 📋 Checklist de Testes Recomendados

### ✅ Funcionalidades Básicas
- [ ] Consultar saldo inicial
- [ ] Consultar cheque especial inicial
- [ ] Fazer depósito simples
- [ ] Fazer pagamento simples
- [ ] Verificar uso de cheque (negativo)

### ✅ Cheque Especial
- [ ] Ativar cheque especial ao ultrapassar saldo
- [ ] Calcular taxa corretamente (20%)
- [ ] Exibir valor restante corretamente
- [ ] Desativar cheque ao quitar dívida

### ✅ Depósitos
- [ ] Depósito simples adiciona ao saldo
- [ ] Depósito com cheque ativo quitação parcial
- [ ] Depósito com cheque ativo quitação completa
- [ ] Message de sucesso é exibida

### ✅ Pagamentos
- [ ] Pagamento sem cheque é bem-sucedido
- [ ] Pagamento com cheque é bem-sucedido
- [ ] Taxa de juros é aplicada corretamente
- [ ] Mensagem de saldo insuficiente funciona
- [ ] Message de sucesso é exibida

### ✅ Formatação
- [ ] Todos os valores têm 2 casas decimais
- [ ] Valores negativos são exibidos corretamente
- [ ] Textos em português estão corretos

### ✅ Menu
- [ ] Menu é exibido depois de cada operação
- [ ] Opção 0 encerra o programa
- [ ] Opção inválida retorna mensagem de erro
- [ ] Scanner funciona corretamente

---

## 📊 Tabela de Cálculo de Cheque Especial

| Depósito Inicial | Limite Cheque | Percentual |
|---|---|---|
| R$ 100.00 | R$ 50.00 | Fixo (≤ R$ 500) |
| R$ 250.00 | R$ 50.00 | Fixo (≤ R$ 500) |
| R$ 500.00 | R$ 50.00 | Fixo (≤ R$ 500) |
| R$ 501.00 | R$ 250.50 | 50% |
| R$ 1000.00 | R$ 500.00 | 50% |
| R$ 2000.00 | R$ 1000.00 | 50% |
| R$ 5000.00 | R$ 2500.00 | 50% |

---

## 📈 Fluxograma de Decisão - Pagamento

```
Usuário quer pagar R$ X
    |
    v
X > Saldo atual?
    |
    +-- Não --> Paga normalmente, deduz do saldo
    |           Fim
    |
    +-- Sim --> X <= Saldo + Limite?
                |
                +-- Não --> Saldo insuficiente!
                |           Operação cancelada
                |           Fim
                |
                +-- Sim --> X > Saldo?
                            |
                            +-- Sim --> Usa cheque especial
                            |           Calcula taxa (20%)
                            |           Ativa flag
                            |           Deduz tudo
                            |           Fim
                            |
                            +-- Não --> Nunca chega aqui
                                        (pois X > Saldo)
```

---

**Última atualização**: Maio de 2026  
**Versão**: 1.0

