# Resultados de Build e Testes - API de Transferência Bancária

## Status do Build

- **Comando**: `mvn clean package`
- **Resultado**: `BUILD SUCCESS` (exit code 0)
- **Artefato**: `target/banking-transfer-api-1.0.0.jar` (JAR executável Spring Boot)
- **Ambiente**: Java 17.0.12, Maven 3.9.16, Windows 10

## Resultados dos Testes

| Suite | Total | Passou | Falhou | Erros | Ignorados | Tempo |
|-------|-------|--------|--------|-------|-----------|-------|
| `com.bank.service.AccountServiceTest` | 5 | 5 | 0 | 0 | 0 | 1.134 s |
| `com.bank.service.TransferServiceTest` | 4 | 4 | 0 | 0 | 0 | 0.138 s |
| **Total** | **9** | **9** | **0** | **0** | **0** | — |

Evidência: `target/surefire-reports/` (XML e TXT por suite).

## Detalhes de Falhas

Nenhuma falha. Todas as 9 asserções passaram.

## Cobertura

- Nenhuma ferramenta de cobertura (ex.: JaCoCo) está configurada no `pom.xml`.
- A estratégia de testes ativa é **Minimal**, que não define piso de cobertura de linha.
- Cobertura funcional: cada requisito funcional possui teste happy-path (ver matriz abaixo).

## Matriz de Verificação de Alvos (final)

| ID do Alvo | Fonte | Esperado | Real | Evidência | Responsável | Veredito |
|------------|-------|----------|------|-----------|-------------|----------|
| FR1.1 | requirements.md §FR1 | Criar conta com agência e número | Implementado | `AccountServiceTest.testCreateAccount`, `AccountController` POST /accounts | build-and-test | Met |
| FR1.2 | requirements.md §FR1 | CPF associado à conta | Implementado | `Account.java` campo `cpf`, `AccountServiceTest.testCreateAccount` | build-and-test | Met |
| FR1.3 | requirements.md §FR1 | Consultar saldo de conta | Implementado | `AccountServiceTest.testGetBalance_Success`, `AccountController` GET /accounts/{id}/balance | build-and-test | Met |
| FR2.1 | requirements.md §FR2 | Transferência entre contas | Implementado | `TransferServiceTest.testTransferSuccess`, `TransferController` POST /transfers | build-and-test | Met |
| FR2.2 | requirements.md §FR2 | Débito na origem e crédito no destino | Implementado | `TransferServiceTest.testTransferSuccess` (saldos 900/600) | build-and-test | Met |
| FR2.3 | requirements.md §FR2 | Negar se origem não existe | Implementado | `TransferServiceTest.testTransferFromAccountNotFound` | build-and-test | Met |
| FR2.4 | requirements.md §FR2 | Negar se saldo insuficiente | Implementado | `TransferServiceTest.testTransferInsufficientFunds` | build-and-test | Met |
| FR2.5 | requirements.md §FR2 | Negar se destino não existe | Implementado | `TransferServiceTest.testTransferToAccountNotFound` | build-and-test | Met |
| FR2.6 | requirements.md §FR2 | Registro de transação único | Implementado | `Transaction.java` + `TransactionRepository.save` em `TransferService` | build-and-test | Met |
| NFR1 | requirements.md §NFR1 | Endpoints REST/JSON e códigos HTTP | Implementado | `AccountController`, `TransferController`, `GlobalExceptionHandler` | build-and-test | Met |
| NFR2 | requirements.md §NFR2 | PostgreSQL e persistência | Implementado (config + JPA) | `application.properties`, entidades `@Entity`, repositórios JPA | build-and-test | Met |
| NFR3 | requirements.md §NFR3 | Sem autenticação (protótipo) | N/A | Fora de escopo por decisão de requisito | build-and-test | N/A |
| CI | plano de code-generation | Testes em CI antes do merge | N/A | O plano não executa a etapa CI Pipeline | ci-pipeline | N/A |

> NFR2: a camada de persistência está implementada e configurada para PostgreSQL; a execução dos testes unitários usa repositórios mockados (não abre conexão real com o banco).
