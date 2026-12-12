# Requirements - API de Transferência entre Contas Bancárias

## Intent Analysis

O objetivo é construir uma API REST para transferência bancária entre contas, permitindo consulta de saldo e criação de contas. O projeto é um protótipo/simulação para aprendizado ou demonstração, sem integração com sistemas bancários reais.

---

## Functional Requirements

### FR1: Gestão de Contas
**FR1.1** - A API deve permitir a criação de novas contas bancárias com número de agência e conta.
**FR1.2** - Cada conta deve ter um CPF associado ao titular.
**FR1.3** - A API deve permitir a consulta de saldo de uma conta específica.

### FR2: Transferência entre Contas
**FR2.1** - A API deve permitir transferência de valores entre duas contas bancárias.
**FR2.2** - A transferência deve subtrair o valor da conta de origem e adicionar à conta de destino.
**FR2.3** - A transferência deve ser negada se a conta de origem não existir.
**FR2.4** - A transferência deve ser negada se a conta de origem não tiver saldo suficiente.
**FR2.5** - A transferência deve ser negada se a conta de destino não existir.
**FR2.6** - Cada transferência deve gerar um registro de transação único.

---

## Non-Functional Requirements

### NFR1: Interface de Comunicação
- A API deve expor endpoints RESTful
- Deve utilizar JSON para requisições e respostas
- Deve utilizar códigos HTTP padrão (200, 201, 400, 404, 500)

### NFR2: Dados
- PostgreSQL como banco de dados relacional
- Persistência de contas e transações

### NFR3: Segurança
- Nenhum requisito de autenticação para este projeto (protótipo)

---

## Constraints

- Este é um projeto de simulação/protótipo
- Sem integração com sistemas bancários externos
- Sem autenticação necessária

---

## Assumptions

- O projeto será desenvolvido em Java com Spring Boot
- Banco de dados PostgreSQL para persistência
- Validações básicas implementadas no código

---

## Out of Scope

- Autenticação e autorização
- Integração com sistemas bancários reais
- Notificações (SMS, e-mail)
- Histórico detalhado de transações (extrato)
- Validação de CPF
- Validação de formato de agência/conta

---

## Open Questions

- Nenhuma questão em aberto no momento