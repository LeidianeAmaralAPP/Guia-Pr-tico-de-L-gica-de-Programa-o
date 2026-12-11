### Visão Geral do Manual de Lógica em Java

O **Manual Prático de Lógica de Programação em Java** foi estruturado para ensinar a construir raciocínio algorítmico com rigor estrutural e clareza de tipos. O material ajuda o iniciante a entender como o Java organiza programas em classes e métodos, como os tipos de dados protegem a consistência das informações e como compilar e executar códigos no terminal sem travar.

### O Que o Manual de Java Cobre

| Etapa / Arquivo | Conceito de Lógica Trabalhado | Aplicação Prática no Código |
|---|---|---|
| `java/README.md` | Compilação (`javac`), execução (`java`) e estrutura de classes e chaves. | Guia prático de como rodar arquivos `.java` e compreender a sintaxe base da linguagem. |
| `SomaEMedia.java` | Variáveis tipadas (`double`), fluxo entrada/processamento/saída e aritmética. | Cálculo de soma e média aritmética com formatação decimal via `System.out.printf`. |
| `ParOuImpar.java` | Operador de resto (`%`) e estrutura condicional (`if` / `else`). | Verificação de paridade com números inteiros (`int`), incluindo pares, ímpares e zero. |
| `MaiorNumero.java` | Operadores de comparação (`>`, `==`) e encadeamento (`else if`). | Comparação entre dois valores contemplando maior, menor e empate. |
| `Tabuada.java` | Laço contado (`for`) e controle de contador (`i++`). | Geração da tabuada de `1` a `10` de forma limpa e estruturada. |
| `ContagemRegressiva.java` | Laço condicional (`while`) e decremento (`atual--`). | Contagem regressiva até zero com controle explícito para evitar loop infinito. |
| `BuscaEmLista.java` | Arrays tipados (`String[]`), percurso por índice e comparação de textos. | Busca de elementos com `.equals()` e tratamento de array vazio ou item não encontrado. |

### Diferenciais da Abordagem em Java

- **Tipagem explícita como aliada do aprendizado:** declarar tipos como `int` ou `double` torna mais visível que tipo de dado cada variável carrega e evita confusões silenciosas de tipo no início da jornada.
- **Comparação correta de strings (`.equals()`):** o módulo destaca um ponto clássico onde iniciantes em Java costumam errar — comparar conteúdo de texto com `.equals()` em vez de `==` — prevenindo bugs desde os primeiros exercícios.
- **Ciclo completo de compilação e execução:** ensina na prática a diferença entre compilar o código-fonte (`.java` → `.class`) e executar a classe resultante, consolidando o entendimento de como a JVM trabalha.
- **Casos de borda testados no `main`:** cada classe traz cenários variados no método `main` (início, fim, ausência, valores iguais e zero) para validar o comportamento real do algoritmo.

### Como Posicionar Este Módulo em Portfólio ou Entrega

Ao apresentar a parte de **Java** do seu repositório, você pode destacar:

1. **Base sólida em linguagem compilada e tipada:** domínio inicial de sintaxe estruturada, blocos `{ }`, métodos estáticos e arrays.
2. **Atenção a armadilhas comuns da linguagem:** tratamento adequado de comparação de strings e atualização de variáveis de controle em laços.
3. **Evolução natural na trilha:** prepara o terreno para tópicos seguintes de Java, como entrada interativa com `Scanner`, coleções dinâmicas (`ArrayList`), tratamento de exceções e Programação Orientada a Objetos (POO).
