# Instruções para agentes de IA neste projeto

Este é um projeto de estudo. Quem pede a mudança está aprendendo, então explicar vale tanto quanto acertar.

## O projeto

- Java 25, Maven, JUnit 6. Sem outras dependências.
- Um pacote por padrão em `src/main/java/br/com/mareanalitica/leetcode/`, um teste por pacote em `src/test/java/`.
- `comum/ListNode` e `comum/TreeNode` são os nós do LeetCode. Não mude a forma deles.

## Ao resolver ou mudar um problema

1. Antes de escrever a solução, escreva ou atualize o teste com os exemplos do enunciado e pelo menos um caso de borda (vazio, um elemento, valores negativos, números grandes).
2. Diga a complexidade de tempo e de memória num comentário no método, e por quê.
3. Não use bibliotecas fora do JDK.
4. Nomes de variáveis em português, como no resto do projeto. Nomes de classes e métodos seguem o LeetCode.
5. Não mude um teste que já existe para fazê-lo passar. Se achar que o teste está errado, pare e explique.

## Antes de dizer que terminou

- `mvn test` precisa passar inteiro, não só o teste novo.
- Mostre o que mudou e a complexidade, em poucas linhas.

## O que não fazer

- Não reescreva soluções que já passam só por estilo.
- Não cole o enunciado do LeetCode nos arquivos; ponha o link.
