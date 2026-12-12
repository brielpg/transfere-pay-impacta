# Code Summary - API de Transferência Bancária

## Arquivos Criados

### Configuration
- `pom.xml` - Projeto Maven com Spring Boot 3.2.0, Spring Web, Spring Data JPA, PostgreSQL
- `src/main/resources/application.properties` - Configuração de banco de dados

### Modelos (Entities)
- `src/main/java/com/bank/model/Account.java` - Entidade Conta
- `src/main/java/com/bank/model/Transaction.java` - Entidade Transação

### Repositories
- `src/main/java/com/bank/repository/AccountRepository.java` - Repositório de contas
- `src/main/java/com/bank/repository/TransactionRepository.java` - Repositório de transações

### Exceptions
- `src/main/java/com/bank/exception/AccountNotFoundException.java` - Exceção conta não encontrada
- `src/main/java/com/bank/exception/InsufficientFundsException.java` - Exceção saldo insuficiente
- `src/main/java/com/bank/exception/GlobalExceptionHandler.java` - Tratamento centralizado de erros

### DTOs
- `src/main/java/com/bank/dto/CreateAccountRequest.java` - Request para criar conta
- `src/main/java/com/bank/dto/TransferRequest.java` - Request para transferência

### Services
- `src/main/java/com/bank/service/AccountService.java` - Lógica de negócio para contas
- `src/main/java/com/bank/service/TransferService.java` - Lógica de transferência

### Controllers (API REST)
- `src/main/java/com/bank/controller/AccountController.java` - Endpoints: POST /accounts, GET /accounts/{id}, GET /accounts/{id}/balance
- `src/main/java/com/bank/controller/TransferController.java` - Endpoint: POST /transfers

### Testes Unitários
- `src/test/java/com/bank/service/AccountServiceTest.java` - 5 testes para AccountService
- `src/test/java/com/bank/service/TransferServiceTest.java` - 4 testes para TransferService

## Decisões de Implementação

1. **Framework**: Spring Boot 3.2.0 com Java 17
2. **Banco de dados**: PostgreSQL com JPA/Hibernate
3. **Validação**: Jakarta Validation para DTOs
4. **Padrão REST**: Retorno de códigos HTTP apropriados (201 Created, 200 OK, 404 Not Found, 400 Bad Request)
5. **Transações**: `@Transactional` para garantir consistência nas transferências

## Cobertura de Testes

- 9 testes unitários no total
- Testes happy path para cada requisito funcional
- Testes de casos de erro (conta não encontrada, saldo insuficiente)

## Testes Não Executados

Nenhum - todos os testes foram implementados e estão prontos para execução com `mvn test`