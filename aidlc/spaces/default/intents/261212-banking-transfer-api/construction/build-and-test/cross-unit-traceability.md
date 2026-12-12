# Cross-Unit Traceability - API de Transferência Bancária

Fonte: `aidlc engine sensor-traceability --stage build-and-test`
Resultado do sensor: **PASS** (`pass: true`, `uncovered: []`)

## Veredito

**PASS** — todos os IDs de requisito rastreados estão cobertos (implementados) ou marcados `N/A` com motivo. Nenhum ID entregue parcialmente a outra unidade (`handed_off` vazio).

## Cobertura por ID

Escopo `express` = execução com zero unidades; a coluna "Unidade" refere-se ao estágio `code-generation` (nível de palco).

| ID | Coberto | Veredito | Unidade / estágio | Arquivo-alvo |
|----|---------|----------|-------------------|--------------|
| FR1.1 | Sim | Coberto | code-generation | `src/main/java/com/bank/model/Account.java` |
| FR1.2 | Sim | Coberto | code-generation | `src/main/java/com/bank/model/Account.java` |
| FR1.3 | Sim | Coberto | code-generation | `src/main/java/com/bank/controller/AccountController.java` |
| FR2.1 | Sim | Coberto | code-generation | `src/main/java/com/bank/controller/TransferController.java` |
| FR2.2 | Sim | Coberto | code-generation | `src/main/java/com/bank/service/TransferService.java` |
| FR2.3 | Sim | Coberto | code-generation | `src/main/java/com/bank/service/TransferService.java` |
| FR2.4 | Sim | Coberto | code-generation | `src/main/java/com/bank/service/TransferService.java` |
| FR2.5 | Sim | Coberto | code-generation | `src/main/java/com/bank/service/TransferService.java` |
| FR2.6 | Sim | Coberto | code-generation | `src/main/java/com/bank/model/Transaction.java` |
| NFR1 | Sim | Coberto | code-generation | `src/main/java/com/bank/controller/AccountController.java` |
| NFR2 | Sim | Coberto | code-generation | `src/main/resources/application.properties` |
| NFR3 | Sim | N/A (fora de escopo: sem autenticação) | code-generation | Sem requisito de autenticação para este protótipo |

## Elementos Não Cobertos

Nenhum.
