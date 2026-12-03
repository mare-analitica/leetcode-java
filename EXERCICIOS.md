# Lista de exercícios

Problemas para fazer sozinho depois de cada aula. Estão na ordem em que costumam ficar mais difíceis dentro de cada padrão; os marcados como difícil são o nível "Hard" do LeetCode.

Como usar:

1. Leia o enunciado no LeetCode e escreva, num papel ou num comentário, a entrada, a saída e as restrições.
2. Escreva o teste com os exemplos do enunciado antes da solução.
3. Tente por 25 minutos sem dica. Travou? Leia a dica daqui. Travou de novo? Volte à aula do padrão.
4. Passou no LeetCode? Escreva a complexidade e o que você erraria se fizesse de novo.

As dicas dizem por onde começar, não a solução inteira.

## Arrays e hash (aula 8)

| Problema | Dica |
| --- | --- |
| [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Ponha tudo num `HashSet`. Só comece a contar uma sequência a partir de um número `n` quando `n - 1` não estiver no conjunto. |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Sem divisão: o produto de tudo à esquerda de `i` vezes o produto de tudo à direita. Duas passadas. |
| [36. Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | Um conjunto por linha, por coluna e por quadrado 3x3. O quadrado de `(l, c)` é `(l / 3) * 3 + c / 3`. |
| [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Soma acumulada num mapa: quantas vezes cada soma já apareceu. Procure `soma - k`. |

## Dois ponteiros (aula 9)

| Problema | Dica |
| --- | --- |
| [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Um ponteiro lê, outro escreve. O que escreve só anda quando aparece um valor novo. |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | O mesmo de cima: copie os não zeros para a frente e preencha o resto com zero. |
| [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Preencha de trás para a frente, para não sobrescrever o que ainda não leu. |
| [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) (difícil) | A água em cada posição depende do menor entre o maior muro à esquerda e o maior muro à direita. Ande pelo lado do muro mais baixo. |

## Janela deslizante (aula 10)

| Problema | Dica |
| --- | --- |
| [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Janela de tamanho fixo: some o que entra, subtraia o que sai. |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | A janela vale enquanto `tamanho - maior contagem de uma letra <= k`. |
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Janela do tamanho de `s1` e um `int[26]` de contagem para cada lado. |
| [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (difícil) | Cresça a janela até cobrir tudo, depois encolha pela esquerda enquanto continuar cobrindo. |

## Pilha (aula 11)

| Problema | Dica |
| --- | --- |
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Número vai para a pilha. Operador tira dois, calcula e devolve o resultado. Cuidado com a ordem na subtração e na divisão. |
| [853. Car Fleet](https://leetcode.com/problems/car-fleet/) | Ordene pela posição, do mais perto do destino ao mais longe, e compare o tempo de chegada de cada carro com o da frota à frente. |
| [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) (difícil) | Pilha de índices em ordem crescente de altura, como em Daily Temperatures. Ao tirar uma barra, você sabe até onde ela se estende. |

## Busca binária (aula 12)

| Problema | Dica |
| --- | --- |
| [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) | A busca binária comum. Quando não acha, `esquerda` termina no lugar certo. |
| [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Trate a matriz como um array só: o índice `i` é a linha `i / colunas`, coluna `i % colunas`. |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Compare o meio com o último elemento para saber de que lado está o mínimo. |
| [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Um mapa de chave para a lista de (tempo, valor). Os tempos chegam em ordem, então a lista já está ordenada para a busca binária. |

## Lista ligada (aula 13)

| Problema | Dica |
| --- | --- |
| [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) | Lento e rápido, como em Linked List Cycle. Quando o rápido chega ao fim, o lento está no meio. |
| [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Adiante um ponteiro `n` passos, depois ande os dois juntos. Use um nó falso no início. |
| [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Some dígito a dígito, como no papel, guardando o "vai um". |
| [143. Reorder List](https://leetcode.com/problems/reorder-list/) | Três problemas que você já sabe: ache o meio, inverta a segunda metade, intercale as duas. |

## Árvores (aula 14)

| Problema | Dica |
| --- | --- |
| [100. Same Tree](https://leetcode.com/problems/same-tree/) | Recursão: os dois nulos, ou os dois com o mesmo valor e as mesmas subárvores. |
| [572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Use o Same Tree em cada nó da árvore maior. |
| [199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Percurso por nível: guarde o último de cada nível. |
| [235. Lowest Common Ancestor of a BST](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Numa árvore de busca, se os dois valores são menores que o nó, desça à esquerda; se maiores, à direita; senão, achou. |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | O percurso em ordem (esquerda, nó, direita) visita os valores em ordem crescente. |

## Heap (aula 15)

| Problema | Dica |
| --- | --- |
| [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | O mesmo heap de mínimo de tamanho `k` da aula, mantido entre as chamadas. |
| [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Heap de máximo pela distância ao quadrado (não precisa de raiz). Tire o topo quando passar de `k`. |
| [621. Task Scheduler](https://leetcode.com/problems/task-scheduler/) | Conte as tarefas. A mais frequente define quantos "buracos" sobram entre as repetições. |
| [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) (difícil) | Dois heaps: um de máximo com a metade menor e um de mínimo com a metade maior, com tamanhos que diferem em no máximo 1. |

## Grafos (aula 16)

| Problema | Dica |
| --- | --- |
| [695. Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | O Number of Islands da aula, mas o `afunda` devolve quantas células afundou. |
| [133. Clone Graph](https://leetcode.com/problems/clone-graph/) | Um mapa de nó original para nó copiado evita copiar o mesmo nó duas vezes. |
| [210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | O Course Schedule da aula, guardando a ordem em que os cursos saem da fila. |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Pense ao contrário: comece pelas bordas de cada oceano e suba para células de altura igual ou maior. |

## Backtracking (aula 17)

| Problema | Dica |
| --- | --- |
| [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | Um nível de recursão por dígito, um ramo por letra daquele dígito. |
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Só abra se ainda houver aberturas sobrando; só feche se houver mais abertos que fechados. |
| [90. Subsets II](https://leetcode.com/problems/subsets-ii/) | Ordene. No ramo "sem", pule todos os repetidos daquele valor de uma vez. |
| [79. Word Search](https://leetcode.com/problems/word-search/) | Marque a célula como usada antes de descer e desmarque na volta. |

## Programação dinâmica (aula 18)

| Problema | Dica |
| --- | --- |
| [746. Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | O Climbing Stairs da aula, somando custo em vez de contar jeitos. |
| [213. House Robber II](https://leetcode.com/problems/house-robber-ii/) | As casas formam um círculo: resolva o House Robber duas vezes, sem a primeira e sem a última. |
| [139. Word Break](https://leetcode.com/problems/word-break/) | `pode[i]` diz se o prefixo de tamanho `i` se quebra em palavras do dicionário. |
| [300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | `maior[i]`: a maior subsequência crescente que termina em `i`. Olhe todos os `j < i`. |
| [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Tabela de duas dimensões: `t[i][j]` para os prefixos de tamanho `i` e `j`. |

## Padrões fora das aulas

Estes três aparecem bastante em entrevistas e não têm aula própria no curso. Cada um usa o que você já viu.

### Trie (árvore de prefixos)

| Problema | Dica |
| --- | --- |
| [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Dá para fazer sem trie, comparando letra a letra. Faça assim primeiro. |
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Cada nó tem `TrieNode[] filhos = new TrieNode[26]` e um `boolean fim`. |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | A trie de cima. No `.`, tente todos os filhos (é um backtracking). |

### Intervalos

| Problema | Dica |
| --- | --- |
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Ordene pelo início. Se o próximo começa antes do fim do atual, junte. |
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Três partes: os que terminam antes do novo, os que se sobrepõem a ele e os que começam depois. |
| [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Ordene pelo fim e fique com quem termina primeiro. |

### Manipulação de bits

| Problema | Dica |
| --- | --- |
| [136. Single Number](https://leetcode.com/problems/single-number/) | `a ^ a == 0` e `a ^ 0 == a`. Faça o XOR de todos. |
| [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | `n & (n - 1)` apaga o bit 1 mais à direita. Conte quantas vezes até zerar. |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | `bits[i] = bits[i >> 1] + (i & 1)`. |
| [268. Missing Number](https://leetcode.com/problems/missing-number/) | Soma esperada menos soma real. Ou XOR de índices e valores. |
| [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) | Em Java, use `>>>` (deslocamento sem sinal), não `>>`. |
