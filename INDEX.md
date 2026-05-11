# 📑 Índice de Documentação - Sistema de Conta Bancária

> Guia completo para usar, entender e manter o Sistema de Conta Bancária NTT DATA

---

## 🗂️ Todos os Documentos

### 1. 📘 README.md
**Tipo**: Guia de Início Rápido  
**Público**: Todos os usuários  
**Conteúdo**:
- ✅ Instalação e execução
- ✅ Como usar o sistema
- ✅ Menu principal
- ✅ Estrutura do projeto
- ✅ Cálculos e fórmulas

👉 **Comece aqui!** Se é a primeira vez, leia este arquivo.

---

### 2. 📗 DOCUMENTAÇÃO.md
**Tipo**: Referência Técnica Completa  
**Público**: Desenvolvedores e analistas  
**Conteúdo**:
- 📌 Visão geral detalhada
- 🏗️ Arquitetura das 3 classes
- 📊 Descrição de cada classe
- 🔧 Métodos com exemplos
- 🔢 Regras de cálculo
- 💡 Detalhes técnicos
- 🚀 Como executar

👉 **Para entender a estrutura interna**, este é o documento essencial.

---

### 3. 🧪 EXEMPLOS_E_TESTES.md
**Tipo**: Exemplos Práticos e Testes  
**Público**: Testadores e desenvolvedores  
**Conteúdo**:
- 🔍 5 casos de uso completos com entrada/saída
- 📋 Checklist de testes
- 🐛 Problemas conhecidos e soluções
- 📊 Tabelas de cálculo
- 📈 Fluxogramas de decisão

👉 **Para testar ou ver exemplos reais**, veja este documento.

---

### 4. 💻 Código-fonte com Javadoc
**Arquivos**:
- `src/Main.java` - Classe principal
- `src/Account.java` - Modelo de conta
- `src/ATM.java` - Gerenciador de operações

**Conteúdo**:
- 📝 Comentários Javadoc em todas as classes
- 🔍 Documentação de cada método
- 📌 Explicações de lógica complexa

👉 **Para entender o código linha por linha**, leia os comentários nos arquivos.

---

## 🎯 Matriz de Navegação

| Eu quero... | Leia... | Por quê... |
|---|---|---|
| **Começar rapidamente** | README.md | Instruções simples e diretas |
| **Entender a estrutura** | DOCUMENTAÇÃO.md | Explicação técnica completa |
| **Ver exemplos práticos** | EXEMPLOS_E_TESTES.md | Casos reais de uso |
| **Testar o sistema** | EXEMPLOS_E_TESTES.md | Checklist e testes automáticos |
| **Aprender Javadoc** | src/*.java | Documentação de código |
| **Entender um método específico** | DOCUMENTAÇÃO.md | Tabelas detalhadas de métodos |
| **Ver cálculos de cheque especial** | DOCUMENTAÇÃO.md ou EXEMPLOS_E_TESTES.md | Fórmulas e exemplos |
| **Debugar um problema** | EXEMPLOS_E_TESTES.md | Seção de problemas conhecidos |

---

## 📄 Resumo de Conteúdo por Arquivo

### MainREADME.md (2,5k palavras)
```
├── 🎯 Funcionalidades
├── 🚀 Início Rápido
├── 📖 Como Usar
├── 📚 Documentação Completa
├── 🏗️ Estrutura do Projeto
├── 🔧 Classes Principais
├── 💰 Cálculo de Cheque Especial
├── 📋 Fluxo de Operações
├── ⚙️ Formatação de Valores
├── ❌ Tratamento de Erros
├── 🧪 Testando o Sistema
└── 📝 Notas Importantes
```

### DOCUMENTAÇÃO.md (5k palavras)
```
├── 📌 Visão Geral
├── 🏗️ Arquitetura do Projeto
├── 📚 Descrição das Classes
│   ├── Account
│   ├── ATM
│   └── Main
├── 📊 Fluxo de Operações (Exemplo Completo)
├── 🔢 Regras de Cálculo
├── 💡 Detalhes Técnicos
└── 🚀 Como Executar
```

### EXEMPLOS_E_TESTES.md (6k palavras)
```
├── 📌 Como Executar
├── 🔍 5 Casos de Teste
│   ├── Operações Normais
│   ├── Ativação de Cheque Especial
│   ├── Quitação de Dívida
│   ├── Saldo Insuficiente
│   └── Depósito Inicial Grande
├── 📋 Checklist de Testes (28 testes)
├── 📊 Tabela de Cálculo de Cheque Especial
└── 📈 Fluxograma de Decisão
```

---

## 🔍 Guia por Objetivo

### 🎓 "Quero Aprender este Projeto"

**Ordem recomendada**:
1. Leia **README.md** (10 min) - Entenda o conceito geral
2. Veja **EXEMPLOS_E_TESTES.md** - Primeiro caso (5 min)
3. Execute o código você mesmo (10 min)
4. Leia **DOCUMENTAÇÃO.md** (20 min) - Entenda a estrutura
5. Estude `src/ATM.java` com comentários (15 min)

**Tempo total**: ~1 hora

---

### 🐛 "Encontrei um Bug!"

**Passo a passo**:
1. Verifique **EXEMPLOS_E_TESTES.md** - Seção de Problemas Conhecidos
2. Execute o caso de teste correspondente em **EXEMPLOS_E_TESTES.md**
3. Compare sua saída com a esperada
4. Se não encontrar a solução, abra o código em `src/`
5. Consulte **DOCUMENTAÇÃO.md** para entender a lógica

---

### ✅ "Preciso Testar o Sistema"

**Usar**:
- **EXEMPLOS_E_TESTES.md** - Todos os 5 casos de teste completos
- **EXEMPLOS_E_TESTES.md** - Checklist de 28 testes específicos
- **EXEMPLOS_E_TESTES.md** - Fluxograma para entender lógica

---

### 📖 "Preciso de Documentação Formal"

**Usar**:
- **DOCUMENTAÇÃO.md** - Referência técnica oficial
- `src/*.java` - Comentários Javadoc
- **README.md** - Visão geral e arquitetura

---

## 🔄 Fluxo de Leitura Recomendado

```
┌─────────────────────────────────┐
│   Começar Aqui: README.md      │
│   (Entender o conceito)         │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ EXEMPLOS_E_TESTES.md            │
│ (Ver casos de uso - Caso 1)    │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ Executar o código você mesmo   │
│ (Fazer um depósito e pagamento) │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ DOCUMENTAÇÃO.md - Seções 1-3   │
│ (Entender classes e métodos)   │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ src/ATM.java (ler código)       │
│ (Ver implementação real)        │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ EXEMPLOS_E_TESTES.md - Casos 2-5│
│ (Testar cenários complexos)    │
└────────────┬────────────────────┘
             │
             v
┌─────────────────────────────────┐
│ DOCUMENTAÇÃO.md - Resto        │
│ (Detalhes técnicos e cálculos) │
└─────────────────────────────────┘
```

---

## 📊 Estatísticas de Documentação

| Métrica | Valor |
|---------|-------|
| **Total de documentos** | 4 (1 README + 1 guia técnico + 1 testes + este índice) |
| **Linhas de documentação** | ~500 linhas |
| **Palavras totais** | ~13,000 palavras |
| **Exemplos práticos** | 5 casos completos |
| **Casos de teste** | 28 testes no checklist |
| **Métodos documentados** | 7 métodos principais |
| **Classes documentadas** | 3 classes |
| **Fluxogramas** | 2 diagramas |
| **Comentários Javadoc** | Em todos os arquivos .java |

---

## 🎯 Checklist de Documentação

Verifique se você tem:

- [ ] ✅ README.md - Guia rápido
- [ ] ✅ DOCUMENTAÇÃO.md - Referência técnica
- [ ] ✅ EXEMPLOS_E_TESTES.md - Casos e testes
- [ ] ✅ Javadoc em Main.java
- [ ] ✅ Javadoc em Account.java
- [ ] ✅ Javadoc em ATM.java
- [ ] ✅ Este índice (INDEX.md)

---

## 🔗 Links Rápidos

```
README.md ..................... Guia de início
DOCUMENTAÇÃO.md ............... Referência técnica
EXEMPLOS_E_TESTES.md ......... Testes e exemplos
INDEX.md ...................... Você está aqui!
```

---

## 💡 Dicas Úteis

### Para Iniciantes
1. Comece com **README.md**
2. Execute o programa seguindo as instruções
3. Veja o **Caso 1** em **EXEMPLOS_E_TESTES.md**

### Para Desenvolvedores
1. Leia **DOCUMENTAÇÃO.md** completamente
2. Estude os arquivos `.java` com Javadoc
3. Execute todos os 5 casos em **EXEMPLOS_E_TESTES.md**

### Para Testadores
1. Estude **EXEMPLOS_E_TESTES.md**
2. Use o checklist de 28 testes
3. Verifique problemas conhecidos

### Para Manutenção
1. Consulte **DOCUMENTAÇÃO.md** para estrutura
2. Use Javadoc nos arquivos `.java` como referência
3. Siga os fluxogramas em **EXEMPLOS_E_TESTES.md**

---

## 📚 Estrutura Recomendada de Estudo

```plaintext
Semana 1:
  Dia 1: Leia README.md (30 min)
  Dia 2: Execute um exemplo (1 hora)
  Dia 3: Estude DOCUMENTAÇÃO.md (1 hora)
  
Semana 2:
  Dia 1: Dive deep em Account.java (30 min)
  Dia 2: Dive deep em ATM.java (1 hora)
  Dia 3: Explore todos os casos de teste (1 hora)

Semana 3:
  Dia 1: Modifique algo (adicione um método) (2 horas)
  Dia 2: Teste suas mudanças (1 hora)
  Dia 3: Revise tudo (1 hora)
```

---

## 🆘 Preciso de Ajuda!

| Pergunta | Resposta está em... |
|----------|----------------------|
| Como instalar? | README.md - Seção "Início Rápido" |
| Como usar? | README.md - Seção "Como Usar" |
| O que são classes? | DOCUMENTAÇÃO.md - Seção "Descrição das Classes" |
| Como funciona cheque especial? | DOCUMENTAÇÃO.md - Seção "Fluxo de Operações" |
| Qual é a taxa de juros? | DOCUMENTAÇÃO.md - Seção "Regras de Cálculo" |
| Tem exemplos? | EXEMPLOS_E_TESTES.md - 5 casos inteiros |
| Meu código não funciona | EXEMPLOS_E_TESTES.md - Seção "Problemas Conhecidos" |
| Quero testar | EXEMPLOS_E_TESTES.md - Seção "Checklist de Testes" |
| Como funciona tal método? | src/ATM.java - Procure o método no Javadoc |

---

## 🎓 Nível de Aprendizado por Documento

| Documento | Iniciante | Intermediário | Avançado |
|---|:---:|:---:|:---:|
| **README.md** | ⭐⭐⭐ | ⭐⭐ | ⭐ |
| **DOCUMENTAÇÃO.md** | ⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐ |
| **EXEMPLOS_E_TESTES.md** | ⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐ |
| **Código Java** | ⭐ | ⭐⭐ | ⭐⭐⭐ |

---

## 📅 Última Atualização

- **Data**: Maio 2026
- **Versão**: 1.0
- **Status**: ✅ Documentação Completa
- **Revisado por**: Sistema de Documentação Automática

---

<div align="center">

### Bem-vindo à Documentação do Sistema de Conta Bancária! 🏦

**Continue com [README.md](./README.md) para começar**

</div>

