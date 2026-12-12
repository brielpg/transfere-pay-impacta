# Code Generation Plan - API de Transferência Bancária

## Summary

- Builds: API REST para transferência bancária em Java/Spring Boot
- Touches: src/main/java (modelos, repositórios, serviços, controladores)
- Tests: ~5-10 testes unitários básicos (happy path)

## Plan Steps

### Step 1: Configuração do Projeto
- [ ] Criar estrutura base do projeto Spring Boot
- [ ] Configurar arquivo pom.xml com dependências (Spring Web, Spring Data JPA, PostgreSQL)
- [ ] Criar arquivo application.properties com configuração de banco de dados

### Step 2: Camada de Dados - Entidades
- [ ] Criar entidade Account (id, agency, accountNumber, cpf, balance)
- [ ] Criar entidade Transaction (id, fromAccountId, toAccountId, amount, timestamp)
- [ ] Criar repositórios (AccountRepository, TransactionRepository)

### Step 3: Camada de Serviço
- [ ] Criar AccountService com métodos: createAccount, getBalance, accountExists
- [ ] Criar TransferService com método: transfer (lógica de transferência com validações)

### Step 4: Camada de Controladores (API REST)
- [ ] Criar AccountController com endpoints: POST /accounts, GET /accounts/{id}/balance
- [ ] Criar TransferController com endpoint: POST /transfers

### Step 5: Tratamento de Erros
- [ ] Criar exception classes: AccountNotFoundException, InsufficientFundsException
- [ ] Criar GlobalExceptionHandler para retornar códigos HTTP apropriados

### Step 6: Testes Unitários
- [ ] Testes para AccountService (criar conta, consultar saldo)
- [ ] Testes para TransferService (transferência bem-sucedida, saldo insuficiente, conta não encontrada)

---

## Traceability

| Step | Requirement |
|------|-------------|
| Step 2 | FR1.1, FR1.2, FR1.3, FR2.6 |
| Step 3 | FR1.1, FR1.2, FR1.3, FR2.1, FR2.2, FR2.3, FR2.4, FR2.5 |
| Step 4 | FR1.1, FR1.3, FR2.1 |
| Step 5 | NFR1 |
| Step 6 | All FRs |

## Assumptions

Nenhuma suposição adicional necessária - os requisitos cobrem o essencial.

## Testing Contract

```json
{
  "version": 1,
  "methodology": "test-after",
  "source": "org",
  "ordering": "implement each applicable testable layer, then write and run that layer's tests.",
  "scope": "express",
  "test_strategy": "minimal",
  "project_type": "greenfield",
  "applicable_notes": [
    {
      "layer": "org",
      "text": "We treat tests as a first-class deliverable in every Bolt. The specific\nmethodology (TDD, BDD, ATDD, or classic test-after) is affirmed at\npractices-discovery and recorded in `team.md` under this heading with explicit\n`Methodology` and `Ordering` fields; Code Generation resolves those fields\nindependently from coverage, tooling, and scope notes.\n\nWhen no posture has been affirmed, our default per scope is:\n- **Methodology**: test-after\n- **Ordering**: implement each applicable testable layer, then write and run\n  that layer's tests.\n- `mvp`, `enterprise`, `feature`, `infra` add an 80% line-coverage\n  floor and CI execution before merge.\n- `bugfix`, `security-patch` add a targeted regression for the specific\n  bug/vulnerability and require the existing suite to remain green.\n- `express` uses the Minimal strategy: requirement-driven unit tests (one per\n  requirement, with a happy-path floor per component); existing tests remain\n  green.\n- `poc`, `refactor`, `workshop`, `classic` add no extra new-test floor and require the\n  existing suite to remain green.\n\nThe active `Test Strategy` still applies in every scope and determines test\nvolume/types. Scope floors are additive; they never reduce or replace the\nselected strategy.\n\nBuild and Test verifies defined coverage floors and affirmed quality targets;\nthey may not be weakened to make a step pass.\n\nAffirm a stricter posture in `team.md` if the team commits to one."
    }
  ],
  "obligations": {
    "strategy": "minimal",
    "strategy_volume": [
      "One verifiable test per requirement at the narrowest effective level.",
      "At least one happy-path unit test per component.",
      "Unit tests are the default; a bugfix/security scope floor may require an integration or E2E regression when that is the narrowest level that reproduces the defect."
    ],
    "scope_floor": [
      "Keep the existing test suite green.",
      "This scope adds no extra new-test floor beyond the selected test strategy."
    ],
    "combination_rule": "Apply every selected-strategy obligation and every scope-floor obligation; neither replaces the other, and a targeted scope regression may add the narrowest necessary test type beyond the strategy default."
  },
  "plan_profile": {
    "methodology": "test-after",
    "runner_step": "Bootstrap the minimal test runner/configuration and record the exact unit-scoped command.",
    "runner_ready_before_first_test": true,
    "testable_layers": [
      "Data model / database behavior",
      "Repository / data access",
      "Business logic",
      "API / endpoint",
      "Frontend behavior"
    ],
    "steps": [
      "Project structure and production configuration skeleton.",
      "Bootstrap the minimal test runner/configuration and record the exact unit-scoped command.",
      "Data model / database behavior - implement.",
      "Data model / database behavior - write and run its tests after implementation.",
      "Repository / data access - implement.",
      "Repository / data access - write and run its tests after implementation.",
      "Business logic - implement.",
      "Business logic - write and run its tests after implementation.",
      "API / endpoint - implement.",
      "API / endpoint - write and run its tests after implementation.",
      "Frontend behavior - implement.",
      "Frontend behavior - write and run its tests after implementation.",
      "Environment/build configuration.",
      "Documentation and traceability."
    ]
  },
  "input_sha256": "sha256:ce2f02ea46044b6608f869d46a335f95f0cb02f9f57ff69f9bb9eec3eaffe578",
  "contract_sha256": "sha256:84a5a3e61887c7d1c1b47e52b3e4f07013bf47372f8d52d0a6cb13a845efc046"
}
```
