# leetcode-api: o Two Sum atrás de uma API

O projeto da aula 19 do módulo de Java. A solução do Two Sum, a mesma da aula 8, vira um endpoint REST com Spring Boot 4.2, valida a entrada e guarda cada chamada num banco H2 em memória com JPA e Hibernate.

É um projeto Maven separado do resto do repositório: tem o seu próprio `pom.xml` e não muda as 36 soluções.

## Rodar

No IntelliJ: **File > Open**, escolha esta pasta `api` (a que tem o `pom.xml`) e rode a classe `LeetcodeApiApplication`.

No terminal, com o Maven Wrapper que vem junto (baixa o Maven na primeira vez):

```bash
./mvnw spring-boot:run      # macOS e Linux
mvnw.cmd spring-boot:run    # Windows
```

A API sobe em `http://localhost:8080`.

## Chamar

```bash
curl -X POST localhost:8080/problemas/two-sum \
  -H "Content-Type: application/json" \
  -d '{"nums": [2, 7, 11, 15], "target": 9}'
```

```json
{"indices":[0,1]}
```

As últimas chamadas ficam em `GET /problemas/two-sum/tentativas`. Uma entrada inválida (sem `nums`, ou com menos de dois números) devolve 400.

## Testes

```bash
./mvnw test
```

São 9 testes: a solução sozinha, o repositório com o banco e a API inteira com chamadas HTTP simuladas.

## Como está organizado

```text
src/main/java/br/com/mareanalitica/leetcodeapi/
  LeetcodeApiApplication.java   o ponto de partida
  solucao/TwoSum.java           a solução, com @Service
  web/TwoSumController.java     o endpoint: recebe JSON, valida, chama a solução, guarda no histórico
  historico/Tentativa.java      a entidade JPA, uma linha da tabela tentativa
  historico/TentativaRepository.java   a interface; o Spring Data escreve o resto
src/main/resources/application.properties
```

O log mostra o SQL que o Hibernate gera (`logging.level.org.hibernate.SQL=debug`), assunto da aula de ORM.
