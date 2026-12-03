# LeetCode em Java, por padrões

As soluções e os testes do módulo "Java do zero e LeetCode por padrões" do curso da Maré Analítica. São 36 problemas do LeetCode, agrupados pelo padrão que resolve cada um: hash, dois ponteiros, janela deslizante, pilha, busca binária, lista ligada, árvore, heap, grafo, backtracking e programação dinâmica.

Cada problema tem um arquivo com a solução comentada e um link para o enunciado no LeetCode. Os enunciados não estão aqui: leia no site.

## O que você precisa

- JDK 25 (o projeto compila com `release 25`). O curso usa o Eclipse Temurin 25.
- IntelliJ IDEA. O plano gratuito basta. Outras ferramentas servem (VS Code com as extensões de Java, Eclipse, NetBeans), mas as aulas mostram o IntelliJ.

## Rodar no IntelliJ

1. **File > Open** e escolha a pasta do projeto (a que tem o `pom.xml`). O IntelliJ reconhece o projeto Maven e baixa o JUnit.
2. Em **File > Project Structure > Project**, confira se o SDK é o 25.
3. Clique com o botão direito em `src/test/java` e escolha **Run 'All Tests'**.

Os 36 testes devem passar. Para rodar só um problema, abra o teste do pacote e clique no triângulo verde ao lado do método.

## Rodar no terminal

Com o Maven instalado:

```bash
mvn test
```

## Como está organizado

```text
src/main/java/br/com/mareanalitica/leetcode/
  comum/         ListNode e TreeNode, com of(...) e toList(...) para montar os exemplos
  metodo/        217 Contains Duplicate, em três versões (aula de complexidade)
  hash/          1, 242, 49
  doisponteiros/ 125, 167, 11, 15
  janela/        121, 3, 209
  pilha/         20, 155, 739
  buscabinaria/  704, 33, 875
  listaligada/   206, 21, 141
  arvore/        104, 226, 102, 98
  heap/          215, 347, 1046
  grafo/         200, 994, 207
  backtracking/  78, 46, 39
  dinamica/      70, 198, 322
src/test/java/...  um teste por pacote, com os exemplos do enunciado e casos de borda
```

No LeetCode, a classe se chama sempre `Solution`. Aqui cada classe tem o nome do problema, para caberem todas no mesmo projeto. Para enviar, copie o método para a classe `Solution` do site.

## Praticar

A lista [EXERCICIOS.md](EXERCICIOS.md) tem mais de 50 problemas por padrão, com uma dica para cada um, inclusive três padrões que as aulas não cobrem: trie, intervalos e manipulação de bits.

Faça cada exercício num pacote seu (`br.com.mareanalitica.leetcode.pratica`, por exemplo), com um teste antes da solução.

## A API com Spring Boot

A pasta [api](api/README.md) é um projeto à parte, da aula 19: o Two Sum atrás de um endpoint REST, com validação, histórico num banco em memória (JPA e Hibernate) e testes. Abra a pasta `api` sozinha no IntelliJ.

## Usando um agente de IA

O arquivo [AGENTS.md](AGENTS.md) diz a um agente de IA como trabalhar neste projeto: o que ele pode mudar, o que ele não pode mudar e o que precisa estar verde antes de dizer que terminou. O `CLAUDE.md` só importa esse arquivo, para o Claude Code ler as mesmas regras.

## Licença

MIT. Veja [LICENSE](LICENSE).
