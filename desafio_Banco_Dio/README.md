# Desafio de Projeto: Criando um Banco Digital com Java e POO

Este repositório contém a implementação de um projeto prático para reforçar os conceitos de Programação Orientada a Objetos (POO) em Java. O desafio consiste em modelar e implementar um sistema bancário digital simples, explorando os pilares fundamentais da POO.

## 📜 Descrição do Projeto

O objetivo era criar a estrutura de um banco digital onde clientes podem ter contas (corrente e poupança) e realizar operações bancárias básicas como saque, depósito e transferência. O projeto foi desenvolvido de forma a aplicar e solidificar o conhecimento nos quatro pilares da POO.

## 🚀 Funcionalidades Implementadas

- **Criação de Clientes:** Cadastro de clientes com nome.
- **Tipos de Contas:**
  - **Conta Corrente:** Possui a funcionalidade de cheque especial.
  - **Conta Poupança:** Conta com rendimento básico (implementação do rendimento pode ser uma melhoria futura).
- **Operações Bancárias:**
  - `depositar()`: Adiciona valor ao saldo da conta.
  - `sacar()`: Retira valor do saldo. O comportamento é polimórfico, tratando de forma diferente a Conta Corrente (com cheque especial) e a Poupança.
  - `transferir()`: Transfere valores entre contas de forma segura, validando o saldo.
- **Geração de Extratos:** Impressão de um extrato simples com as informações do titular e saldo.
- **Numeração Automática de Contas:** Cada conta criada recebe um número sequencial único, gerenciado por um atributo estático.

## 🛠️ Tecnologias e Conceitos Aplicados

- **Linguagem:** Java 11 (ou superior)
- **Paradigma:** Programação Orientada a Objetos (POO)
- **Pilares da POO Explorados:**
  - **Abstração:** Modelagem das entidades do mundo real (Cliente, Conta) em classes.
  - **Encapsulamento:** Proteção dos dados internos das classes, expondo apenas o necessário através de métodos públicos.
  - **Herança:** Reutilização de código através da classe abstrata `Conta` e sua especialização nas classes `ContaCorrente` e `ContaPoupanca`.
  - **Polimorfismo:** Sobrescrita do método `sacar()` na classe `ContaCorrente` para implementar um comportamento específico (o cheque especial).
- **Ferramentas:**
  - Git & GitHub para versionamento de código.
  - IDE (Eclipse, IntelliJ, etc.) para desenvolvimento.

## ⚙️ Como Executar

1. Clone este repositório: `git clone https://github.com/[SEU-NOME-DE-USUARIO]/[NOME-DO-SEU-REPOSITORIO].git`
2. Abra o projeto em sua IDE Java de preferência.
3. Localize e execute o arquivo `Main.java`. A simulação das operações bancárias será exibida no console.