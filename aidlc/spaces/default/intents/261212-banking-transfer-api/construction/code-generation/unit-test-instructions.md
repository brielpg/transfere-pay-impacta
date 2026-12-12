# Unit Test Instructions - API de Transferência Bancária

## Test Framework

- Framework: JUnit 5
- Mocking: Mockito
- Build Tool: Maven

## Como Executar os Testes

Na raiz do projeto, execute:

```bash
mvn test
```

Para executar apenas os testes unitários (sem integração):

```bash
mvn test -Dtest=*ServiceTest
```

## Cobertura de Testes Esperada

- **Minimal strategy**: Testes happy path para cada requisito funcional
- Aproximadamente 5-10 testes no total

## Testes a Implementar

### AccountServiceTest
1. `testCreateAccount` - Criar conta com sucesso
2. `testGetBalance` - Consultar saldo de conta existente
3. `testAccountNotFound` - Lançar exceção para conta inexistente

### TransferServiceTest
1. `testTransferSuccess` - Transferência bem-sucedida entre contas
2. `testTransferInsufficientFunds` - Negar transferência por saldo insuficiente
3. `testTransferFromAccountNotFound` - Negar transferência de conta inexistente
4. `testTransferToAccountNotFound` - Negar transferência para conta inexistente

## Mocking

- Utilizar `@Mock` para repositórios
- Utilizar `@InjectMocks` para serviços
- Configurar comportamento com `when()` e `thenReturn()`

## Dados de Teste

- Criar contas de teste com saldos variados
- Testar casos de borda: saldo zero, valor máximo de transferência