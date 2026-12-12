# Requirements Analysis - Clarifying Questions

**Project:** API de transferência entre contas bancárias

## Questão 1: Linguagem e Framework

Qual linguagem de programação e framework você prefere usar para esta API?

A. Node.js com Express
B. Python com FastAPI
C. Java com Spring Boot
D. C# com .NET
E. Go com Gin ou Fiber
X. Other (please specify)

[Answer]: C. Java com Spring Boot

---

## Questão 2: Banco de Dados

Qual banco de dados você pretende utilizar?

A. PostgreSQL
B. MySQL
C. MongoDB
D. SQLite (para desenvolvimento)
E. Outro
X. Other (please specify)

[Answer]: A. PostgreSQL

---

## Questão 3: Autenticação

Que tipo de autenticação a API deve implementar?

A. JWT (JSON Web Tokens)
B. OAuth 2.0
C. API Keys
D. Básica (usuário/senha)
E. Nenhuma autenticação necessária para este projeto
X. Other (please specify)

[Answer]: E. Nenhuma autenticação necessária para este projeto

---

## Questão 4: Escopo da API

Quais funcionalidades a API deve incluir? (selecione todas as aplicáveis)

A. Transferência entre contas (funcionalidade principal)
B. Consulta de saldo
C. Extrato/Histórico de transações
D. Criação de contas
E. Validação de dados bancários (CPF, agência, conta)
X. Other (please specify)

[Answer]: A, B, D

---

## Questão 5: Simulação ou Integração Real

Este projeto é uma simulação/protótipo ou deve se integrar com sistemas bancários reais?

A. Simulação/Protótipo - apenas para aprendizado ou demonstração
B. Integração com sistemas existentes - preciso de connectors/adapters
C. MVP completo com estrutura para futura integração
X. Other (please specify)

[Answer]: A

---

## Questão 6: Tratamento de Erros

Como a API deve tratar erros e exceções?

A. Códigos HTTP padrão com mensagens claras
B. Estrutura de resposta consistente com código de erro e mensagem
C. Logs detalhados para debugging
D. Todos os anteriores
X. Other (please specify)

[Answer]: A. Códigos HTTP padrão com mensagens claras

---

## Questão 7: Validações

Quais validações são necessárias para uma transferência?

A. Verificar se conta de origem existe e tem saldo
B. Verificar se conta de destino existe
C. Validar formato de agência e conta
D. Validar CPF do titular
E. Todas as anteriores
X. Other (please specify)

[Answer]: A. Verificar se conta de origem existe e tem saldo

---

## Questão 8: Testes

Que nível de cobertura de testes você espera?

A. Testes básicos de endpoints (happy path)
B. Testes unitários + testes de integração
C. Testes de unidade, integração e mocks de serviços externos
D. Cobertura de 80% ou mais
X. Other (please specify)

[Answer]: A. Testes básicos de endpoints (happy path)