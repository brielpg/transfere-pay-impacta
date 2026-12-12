# Instruções de Build - API de Transferência Bancária

## Pré-requisitos

- **Java 17** (JDK 17) — verificado: `java version "17.0.12"`
- **Maven 3.8+** — verificado: Apache Maven 3.9.16
- Acesso à internet na primeira execução para baixar dependências do Maven Central
- PostgreSQL 14+ apenas para execução da aplicação em runtime (os testes unitários não exigem banco)

## Instalação de Dependências

As dependências são declaradas no `pom.xml` e baixadas automaticamente pelo Maven:

```bash
mvn dependency:resolve
```

Dependências principais:
- `spring-boot-starter-web` — camada REST
- `spring-boot-starter-data-jpa` — persistência
- `spring-boot-starter-validation` — validação de DTOs
- `postgresql` — driver JDBC (runtime)
- `spring-boot-starter-test` — JUnit 5 + Mockito (teste)

## Configuração de Ambiente

- `src/main/resources/application.properties` já contém a configuração de conexão com PostgreSQL
  (`jdbc:postgresql://localhost:5432/banking_db`). Ajuste usuário/senha conforme o ambiente local.
- Para execução da aplicação é necessário um banco PostgreSQL acessível com o schema `banking_db`.
- Os testes unitários usam repositórios mockados e **não** exigem banco de dados nem variáveis de ambiente.

## Comandos de Build

```bash
# Compilar o código-fonte (sem testes)
mvn -q -DskipTests compile

# Empacotar (compila, executa os testes e gera o JAR)
mvn clean package
```

O artefato gerado é `target/banking-transfer-api-1.0.0.jar` (JAR executável do Spring Boot).

## Verificação do Build

- O build é considerado bem-sucedido quando o Maven imprime `BUILD SUCCESS` e o JAR é gerado em `target/`.
- Os testes unitários são executados durante `mvn package`; resultados em `target/surefire-reports/`.

## Solução de Problemas Comuns

| Problema | Causa Provável | Solução |
|----------|----------------|---------|
| `incompatible types` na compilação | Tipos genéricos divergentes (ex.: `Map.of` com tipos mistos) | Ajustar o tipo genérico do retorno |
| Falha de conexão ao iniciar a aplicação | PostgreSQL indisponível ou credenciais erradas | Subir o PostgreSQL e revisar `application.properties` |
| `UnnecessaryStubbingException` nos testes | Stub do Mockito não utilizado | Remover o `when(...)` não usado |
| Build lento na primeira execução | Download de dependências | Aguardar; execuções seguintes usam o cache local |
