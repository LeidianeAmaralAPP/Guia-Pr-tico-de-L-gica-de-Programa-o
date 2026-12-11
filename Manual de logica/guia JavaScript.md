# Visão Geral do Manual de Lógica em JavaScript

O **Manual Prático de Lógica de Programação em JavaScript** foi estruturado para ensinar a construir raciocínio algorítmico em uma linguagem versátil, presente tanto nos navegadores web quanto no servidor via **Node.js**. O material guia o iniciante na escrita de funções claras, no uso consciente de `const` e `let`, na comparação segura de valores e na execução prática de scripts no terminal ou no console do navegador.

## O Que o Manual de JavaScript Cobre

| Etapa | Conceito de Lógica Trabalhado | Objetivo do Exercício |
|---|---|---|
| Execução e primeiros passos | Execução via `node`, uso do console do navegador (`F12`) e boas práticas iniciais. | Como executar arquivos `.js` pelo terminal ou testar comandos no navegador. |
| Soma e média | Variáveis (`const`), fluxo entrada/processamento/saída e aritmética. | Cálculo de soma e média com formatação decimal via `.toFixed(2)` e *template strings*. |
| Par ou ímpar | Operador de módulo (`%`), igualdade estrita (`===`) e condicional (`if` / `else`). | Verificação de paridade testando números pares, ímpares e zero. |
| Comparação de números | Operadores de comparação (`>`, `===`) e encadeamento (`else if`). | Comparação entre dois valores contemplando maior, menor e empate. |
| Tabuada | Laço contado (`for`) e controle de contador (`let i = 1; i <= 10; i++`). | Geração da tabuada de `1` a `10` de forma limpa e legível. |
| Contagem regressiva | Laço condicional (`while`) e decremento (`atual--`). | Contagem regressiva até zero com controle explícito para evitar loop infinito. |
| Busca em lista | Arrays (`Array.length`), percurso por índice e busca com retorno antecipado. | Localização de elementos em arrays e tratamento de array vazio ou item ausente. |

## Diferenciais da Abordagem em JavaScript

- **Uso seguro de `const`, `let` e `===`:** o módulo destaca desde o início a preferência por `const` quando o valor não muda, `let` quando há reatribuição (como em contadores de `while`) e `===` para igualdade estrita, reduzindo bugs de coerção de tipos.
- **Dupla possibilidade de execução:** mostra como executar arquivos `.js` com **Node.js** (`node nome-do-arquivo.js`) ou testar comandos rapidamente no **Console do navegador**, facilitando o estudo em ambientes variados.
- **Mensagens claras com *template strings*:** o uso de crases (`\`... \${variavel} ...\``) torna a leitura da saída no `console.log` limpa e didática para quem está começando.
- **Validação de cenários reais e casos de borda:** pratique situações como valores iguais, zero, array vazio e buscas no início, no fim ou por itens inexistentes.

## Como Posicionar Este Módulo em Portfólio ou Entrega

Ao apresentar a parte de **JavaScript** do seu repositório, você pode destacar:

1. **Domínio inicial de lógica e sintaxe moderna:** uso consistente de funções, *template strings*, arrays e estruturas de controle em JavaScript.
2. **Prevenção de erros clássicos da linguagem:** atenção à igualdade estrita, escopo/mutabilidade de variáveis e condições de parada em laços.
3. **Base para desenvolvimento web e aplicações:** serve como fundação direta para avançar em manipulação do DOM, requisições assíncronas, frameworks front-end (como React) e back-end com Node.js.
