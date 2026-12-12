# API de Transferência entre Contas Bancárias

Este projeto foi desenvolvido utilizando **AI-DLC** (AI-Driven Development Life Cycle), uma metodologia estruturada de desenvolvimento de software orientada por IA.

## 🚀 Visão Geral do Projeto

API REST para transferência bancária entre contas, desenvolvida em **Java com Spring Boot** e **PostgreSQL**.

### Funcionalidades Implementadas

- **Criação de contas** bancárias com agência, número da conta e CPF
- **Consulta de saldo** de contas existentes
- **Transferência** entre contas com validações de saldo e existência
- **Tratamento de erros** com códigos HTTP apropriados (400, 404, 500)

### Tecnologias

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5 + Mockito (testes)

---

## 📁 Estrutura do Projeto

```
trabalho-da-faculdade/
├── pom.xml                          # Configuração Maven
├── src/
│   ├── main/
│   │   ├── java/com/bank/
│   │   │   ├── BankingTransferApplication.java
│   │   │   ├── controller/          # Controladores REST
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── exception/           # Exceções personalizadas
│   │   │   ├── model/               # Entidades JPA
│   │   │   ├── repository/          # Repositórios JPA
│   │   │   └── service/             # Lógica de negócio
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/bank/service/   # Testes unitários
├── aidlc/                           # Registro AI-DLC
└── .kiro/                           # Configurações AI-DLC
```

---

## 🔧 Como Executar

### Pré-requisitos

- Java 17
- Maven 3.8+
- PostgreSQL 14+

### Configuração do Banco de Dados

Crie um banco de dados PostgreSQL:

```sql
CREATE DATABASE banking_db;
```

Configure as credenciais em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/banking_db
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

### Executando a Aplicação

```bash
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`

### Executando os Testes

```bash
mvn test
```

---

## 📡 Endpoints da API

### Criar Conta
```
POST /accounts
{
  "agency": "1234",
  "accountNumber": "56789-0",
  "cpf": "12345678900",
  "initialBalance": 1000.0
}
```

### Consultar Saldo
```
GET /accounts/{id}/balance
```

### Transferência
```
POST /transfers
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 100.0
}
```

---

## 📊 Registro AI-DLC

Este projeto foi construído utilizando a metodologia AI-DLC (AI-Driven Development Life Cycle). Todo o processo de desenvolvimento foi registrado e pode ser encontrado nos diretórios abaixo.

### Fluxo de Trabalho AI-DLC

#### Perguntas e Respostas (Requirements Analysis)

**Localização:** `aidlc/spaces/default/intents/261212-banking-transfer-api/inception/requirements-analysis/`

| Arquivo | Descrição |
|---------|-----------|
| `requirements-analysis-questions.md` | Perguntas geradas para elicitar requisitos |
| `requirements.md` | Requisitos funcionais e não-funcionais documentados |
| `traceability.json` | Rastreabilidade dos IDs de requisitos |

**Respostas do Usuário (registradas):**

1. **Linguagem/Framework:** Java com Spring Boot
2. **Banco de Dados:** PostgreSQL
3. **Autenticação:** Nenhuma (projeto protótipo)
4. **Escopo:** Transferência entre contas, consulta de saldo, criação de contas
5. **Tipo:** Simulação/Protótipo
6. **Tratamento de Erros:** Códigos HTTP padrão
7. **Validações:** Verificar saldo e existência de contas
8. **Testes:** Testes básicos de endpoints (happy path)

#### Aprovações Registradas

| Stage | Status | Local do Registro |
|-------|--------|-------------------|
| Requirements Analysis | Aprovado | `aidlc/spaces/default/intents/261212-banking-transfer-api/inception/requirements-analysis/` |
| Code Generation | Aprovado | `aidlc/spaces/default/intents/261212-banking-transfer-api/construction/code-generation/` |

### Artefatos Gerados

#### Code Generation

**Localização:** `aidlc/spaces/default/intents/261212-banking-transfer-api/construction/code-generation/`

| Arquivo | Descrição |
|---------|-----------|
| `code-generation-plan.md` | Plano de geração de código com passos detalhados |
| `unit-test-instructions.md` | Instruções para execução de testes |
| `code-summary.md` | Resumo do código gerado |
| `traceability.json` | Rastreabilidade de requisitos para código |

### Código Fonte Gerado

O código da aplicação foi gerado em:

- `src/main/java/com/bank/` - Código principal
- `src/test/java/com/bank/` - Testes unitários

### Decisões de Qualidade

#### Respostas às Perguntas do Agente

O usuário respondeu todas as 8 perguntas do estágio de Requirements Analysis, permitindo definir:

- Stack tecnológica (Java/Spring Boot + PostgreSQL)
- Escopo funcional completo
- Tipo de projeto (protótipo/simulação)
- Nível de testes esperado

#### Correções e Ajustes

O projeto foi desenvolvido seguindo o plano express (6 estágios), com as seguintes características:

- **Minimal depth**: Escopo enxuto focado na funcionalidade principal
- **Minimal test strategy**: Testes happy path por requisito
- **Plan approval off**: Aprovação de plano desabilitada para escopo express

---

## 📂 Estrutura AI-DLC

### Diretório `aidlc/`

```
aidlc/
├── spaces/default/
│   └── intents/
│       └── 261212-banking-transfer-api/
│           ├── inception/
│           │   └── requirements-analysis/
│           │       ├── requirements.md
│           │       ├── requirements-analysis-questions.md
│           │       └── traceability.json
│           └── construction/
│               └── code-generation/
│                   ├── code-generation-plan.md
│                   ├── unit-test-instructions.md
│                   ├── code-summary.md
│                   └── traceability.json
└── .aidlc-engine/                    # Engine state (interno)
```

### Diretório `.kiro/`

```
.kiro/
├── skills/aidlc/                     # Skill AI-DLC
├── aidlc-common/
│   ├── stages/                       # Definição dos estágios
│   └── protocols/                    # Protocolos de execução
└── knowledge/                        # Conhecimento base
```

---

## 🔍inspecting the AI-DLC Workflow

Para inspecionar o workflow AI-DLC utilizado neste projeto:

### Status do Workflow

```bash
aidlc --status
```

### Verificar Configurações

```bash
aidlc doctor
```

### Listar Intenções

```bash
aidlc intent
```