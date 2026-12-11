# Lógica de Programação: primeiros passos com Git, GitHub e código

## 1. Boas-vindas e como usar este manual

Este repositório é um espaço de estudo para quem está começando do zero. Aqui você vai aprender a organizar instruções para resolver problemas e praticar os mesmos fundamentos em **Python**, **Java** e **JavaScript**.

Estude com calma: leia uma ideia, tente explicá-la com suas próprias palavras e depois escreva o código sem copiar. Errar faz parte. Quando algo não funcionar, leia a mensagem com atenção, confira uma linha de cada vez e tente novamente. Você não precisa memorizar tudo de uma vez.

**Ordem recomendada:**

1. Leia os conceitos essenciais da seção 2.
2. Siga a seção 3 para aprender a guardar e compartilhar seus arquivos com Git e GitHub.
3. Use a seção 4 para abrir e executar os exemplos.
4. Resolva os exercícios da seção 5, começando pelos mais simples.
5. Volte à seção 6 para revisar hábitos que ajudam a manter seus estudos organizados.

Este guia chama de **repositório** o projeto e seus arquivos organizados em um só lugar. Pense nele como uma pasta de projeto que também pode guardar um histórico das mudanças.

## 2. Conceitos essenciais de Lógica de Programação (sem complicação)

**Lógica de programação** é organizar passos claros para que o computador resolva uma tarefa. É como explicar uma receita: se uma instrução estiver fora de ordem ou faltar, o resultado pode sair diferente do esperado.

### Algoritmo e entrada, processamento e saída

Um **algoritmo** é uma sequência de passos para chegar a um resultado. Para fazer um sanduíche, por exemplo: pegar o pão, colocar o recheio e servir. Um programa segue a mesma ideia:

```text
ENTRADA             PROCESSAMENTO                 SAÍDA
dois números   ->   somar os números         ->   mostrar o total
```

- **Entrada:** informação que o programa recebe, como um número digitado.
- **Processamento:** conta ou decisão feita com essa informação.
- **Saída:** resposta mostrada para a pessoa.

### Variáveis e tipos de dados

Uma **variável** é como uma caixinha com nome onde guardamos uma informação para usar depois. Por exemplo, uma etiqueta `idade` pode guardar o número `20`. O valor pode mudar durante o programa.

O **tipo de dado** indica que espécie de informação está na caixinha:

| Tipo | Para que serve | Exemplo |
|---|---|---|
| Inteiro | Número sem parte decimal | `8` |
| Decimal | Número com parte decimal | `3.5` |
| Texto | Palavras ou caracteres | `"Ana"` |
| Lógico | Uma resposta de verdadeiro ou falso | `True` / `False` |

### Operadores

**Operadores** são sinais que fazem contas ou comparações, como os símbolos de uma calculadora:

| Operador | Significado | Exemplo |
|---|---|---|
| `+`, `-`, `*`, `/` | Somar, subtrair, multiplicar e dividir | `4 + 2` resulta em `6` |
| `%` | Resto de uma divisão | `7 % 2` resulta em `1` |
| `==`, `!=` | Igual e diferente | `idade == 18` |
| `>`, `<`, `>=`, `<=` | Maior, menor, maior ou igual, menor ou igual | `nota >= 7` |
| `and`, `or`, `not` | E, ou, não (juntam ou invertem condições) | `tem_ingresso and tem_documento` |

### Condicionais: “se” e “senão”

Uma **condicional** é uma escolha, como decidir levar um guarda-chuva **se** estiver chovendo; **senão**, sair sem ele. O programa testa uma condição e escolhe o caminho correspondente.

```python
temperatura = 18

if temperatura < 20:  # se a temperatura for menor que 20
    print("Leve um casaco.")
else:                  # senão
    print("Pode sair sem casaco.")
```

### Laços de repetição

Um **laço** (ou loop) repete instruções, como contar os degraus enquanto sobe uma escada. Use `for` quando souber quantas vezes repetir; use `while` quando a repetição depender de uma condição.

```python
for numero in range(1, 4):  # repete com 1, 2 e 3
    print(numero)
```

### Funções

Uma **função** é um pequeno conjunto de instruções com nome, como uma receita que você pode usar várias vezes. Ela pode receber informações, chamadas **parâmetros**, e devolver um resultado.

```python
def dobro(numero):        # "numero" é a informação recebida
    return numero * 2     # devolve o resultado

print(dobro(5))           # mostra 10
```

### O mesmo raciocínio em três linguagens

Este exemplo verifica se um número é par. A lógica é a mesma: se o resto da divisão por 2 for zero, ele é par; caso contrário, é ímpar. Repare que cada linguagem escreve as instruções de um jeito próprio.

**Python**

```python
numero = 8
if numero % 2 == 0:
    print("Par")
else:
    print("Ímpar")
```

**Java**

```java
int numero = 8;
if (numero % 2 == 0) {
    System.out.println("Par");
} else {
    System.out.println("Ímpar");
}
```

**JavaScript**

```javascript
const numero = 8;
if (numero % 2 === 0) {
  console.log("Par");
} else {
  console.log("Ímpar");
}
```

## 3. Guia passo a passo para iniciantes no Git e GitHub

### Git e GitHub: qual é a diferença?

- **Git** é um programa instalado no computador que registra versões dos arquivos. É como um histórico de rascunhos que permite saber o que mudou e quando.
- **GitHub** é um site onde você pode guardar repositórios na nuvem e compartilhá-los com outras pessoas. Pense nele como uma estante online para projetos.

O Git funciona no seu computador; o GitHub recebe e compartilha as cópias que você enviar. Para começar, instale o Git pelo [site oficial](https://git-scm.com/downloads) e confirme no terminal:

```bash
git --version
```

O **terminal** é um aplicativo em que você digita comandos para o computador, em vez de clicar em botões. No Windows, você pode usar o PowerShell ou o terminal integrado do VS Code.

Na primeira utilização, informe seu nome e o e-mail associado à sua conta:

```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu-email@example.com"
```

Troque os textos entre aspas pelos seus dados. Essa configuração identifica quem fez cada registro de mudança.

### Criar uma conta e um repositório no GitHub

1. Acesse [github.com](https://github.com/) e escolha **Sign up** (criar conta). Informe seu e-mail, crie uma senha e siga as etapas de confirmação mostradas pelo site.
2. Entre na conta e clique em **New repository** (novo repositório).
3. Dê um nome ao projeto, por exemplo `logica-de-programacao`. Selecione **Public** para que outras pessoas possam ver o projeto.
4. Marque **Add a README file** se estiver começando um projeto novo pelo site. Esse arquivo é uma apresentação com instruções do projeto.
5. Clique em **Create repository**. A página do projeto mostrará seu endereço; use o botão **Code** para copiá-lo.

Um **clone** é uma cópia do repositório do GitHub criada no seu computador. Para clonar, abra o terminal (no Windows, o PowerShell ou o terminal do VS Code), vá até a pasta onde quer guardar o projeto e execute o comando com o endereço copiado:

```bash
git clone https://github.com/SEU-USUARIO/logica-de-programacao.git
cd logica-de-programacao
```

Substitua `SEU-USUARIO` pelo seu nome de usuário no GitHub. `cd` significa entrar na pasta indicada. Se você já tem este projeto no computador, não precisa cloná-lo novamente.

### Baixar novidades do GitHub

Quando houver mudanças no GitHub que ainda não chegaram ao seu computador, entre na pasta do projeto e use:

```bash
git pull
```

`pull` baixa as novidades e as integra à sua cópia local. Antes, confira se suas próprias alterações estão salvas; mudanças simultâneas no mesmo trecho podem pedir uma resolução manual.

### Salvar e enviar suas alterações

Depois de editar ou criar arquivos, execute estes comandos, dentro da pasta do repositório:

```bash
git status
git add .
git commit -m "Adiciona exemplo de par ou ímpar"
git push
```

O que cada etapa faz:

1. `git status` mostra quais arquivos mudaram.
2. `git add .` prepara as mudanças da pasta atual para serem registradas. O ponto significa “esta pasta e o que está dentro dela”; confira o resultado de `git status` antes de continuar.
3. `git commit -m "mensagem"` cria um registro das mudanças preparadas. Um **commit** é como uma página datada no histórico, e a mensagem deve resumir a alteração.
4. `git push` envia os commits do computador para o GitHub.

Uma **branch** (ramificação) é uma linha de trabalho separada dentro do projeto, como um rascunho paralelo para experimentar uma ideia sem mexer diretamente na versão principal. Você pode estudar os exemplos sem criar uma branch; por enquanto, basta saber que ela existe.

### Erros comuns: respire, confira e tente novamente

| Mensagem ou situação | O que fazer |
|---|---|
| `git` não é reconhecido ou não encontrado | Instale o Git pelo site oficial, feche e reabra o terminal e tente `git --version` novamente. |
| `not a git repository` | Você provavelmente está fora da pasta do projeto. Use `cd nome-da-pasta` e tente `git status` de novo. |
| `nothing to commit` | O Git não encontrou mudança nova para registrar. Confira se salvou o arquivo e se está na pasta certa com `git status`. |
| O envio foi recusado porque há novidades no GitHub | Primeiro, use `git pull --rebase origin main`; depois, tente `git push`. `origin` é o apelido que o Git normalmente dá ao repositório no GitHub, e `main` é o nome comum da branch principal. `--rebase` reaplica seus commits depois das novidades baixadas. Se a branch principal tiver outro nome, substitua `main` pelo nome mostrado em `git status`. |
| Apareceram marcadores de conflito, como `<<<<<<<` | Abra o arquivo indicado, escolha o conteúdo correto, apague os marcadores e salve. Para concluir o rebase, execute `git add nome-do-arquivo` e depois `git rebase --continue`; se aparecer outro conflito, repita esses passos. `git rebase --abort` cancela o rebase e volta ao estado anterior. Se ficar em dúvida, não apague conteúdo às pressas: peça ajuda mostrando a mensagem completa e o trecho em conflito. |
| O GitHub pediu autenticação | Siga a janela ou instrução de autenticação aberta pelo Git. Se a senha da conta não funcionar no terminal, use o método de autenticação indicado pelo próprio GitHub. |

Mensagens de erro não significam que você estragou tudo. Leia-as com calma e procure o nome do arquivo ou comando mencionado; muitas vezes elas indicam exatamente o próximo passo.

## 4. Estrutura do repositório e como rodar cada linguagem

As pastas abaixo guardam exemplos introdutórios equivalentes, um em cada linguagem:

```text
.
├── README.md
├── python/
│   └── exemplo.py
├── java/
│   └── Exemplo.java
└── javascript/
    └── exemplo.js
```

Para executar os exemplos, você precisa instalar as ferramentas correspondentes. Não é necessário baixar código ou recursos adicionais para estes arquivos.

### Python

# Guia Prático de Lógica de Programação em Python

O **Python** é conhecido por ter uma leitura muito próxima do inglês cotidiano, sem excesso de chaves `{}` ou ponto e vírgula `;`. Aqui, os blocos de código são organizados pela **indentação** (os espaços no início da linha).

## Como executar os arquivos desta pasta

Abra o terminal na raiz do projeto e digite:

```bash
python python/01_soma_e_media.py
```

1. Instale o Python pelo [site oficial](https://www.python.org/downloads/). No Windows, marque **Add Python to PATH** durante a instalação, se essa opção aparecer.
2. Abra um terminal e confira a instalação:

   ```bash
   python --version
   ```

3. Na pasta principal do projeto, rode:

   ```bash
   python python/exemplo.py
   ```

   No Windows, se o comando `python` não for reconhecido, tente `py python/exemplo.py`. O programa pedirá um número; digite, por exemplo, `8` e pressione Enter.

### Java

1. Instale um **JDK** (Kit de Desenvolvimento Java), que inclui o compilador — programa que transforma o código Java em um formato executável — pelo [site do Oracle](https://www.oracle.com/java/technologies/downloads/) ou por outra distribuição confiável do OpenJDK.
2. Confira se os comandos estão disponíveis:

   ```bash
   javac -version
   java -version
   ```

3. Na pasta principal do projeto, compile e execute:

   ```bash
   javac java/Exemplo.java
   java -cp java Exemplo
   ```

   `javac` transforma o arquivo `.java` em um arquivo que a máquina Java consegue executar. O nome da classe pública e o nome do arquivo precisam coincidir: neste caso, ambos são `Exemplo`. Quando o programa pedir um número, digite `8` e pressione Enter.

### JavaScript

Para executar JavaScript fora do navegador, instale o **Node.js**, um programa que permite rodar JavaScript no computador sem abrir uma página web, pelo [site oficial](https://nodejs.org/) e confira:

```bash
node --version
```

Na pasta principal do projeto, execute o exemplo:

```bash
node javascript/exemplo.js
```

Digite `8` quando o programa pedir um número. O Node.js executa JavaScript no terminal. Para testar uma instrução curta no navegador, abra as ferramentas de desenvolvedor (normalmente `F12`), selecione **Console** e digite, por exemplo, `console.log("Olá!")`.

## 5. Trilha de exercícios práticos progressivos

Resolva cada exercício primeiro em uma linguagem. Depois, se quiser, repita-o nas outras pastas. Antes de programar, escreva em português os passos que o programa deve seguir.

| Nível | Exercício | O que praticar | Pastas sugeridas |
|---|---|---|---|
| Básico | Leia dois números e mostre a soma. | Entrada, variáveis e operador `+`. | `python/`, `java/` e `javascript/` |
| Básico | Leia três notas e mostre a média. | Contas e números decimais. | `python/` |
| Básico | Informe se um número é par ou ímpar. | Resto da divisão (`%`) e condicional. | `python/`, `java/` e `javascript/` |
| Básico | Leia dois números e mostre qual é o maior; trate também o caso de serem iguais. | Comparações e caminhos alternativos. | `python/` e `javascript/` |
| Básico | Mostre a tabuada de um número de 1 a 10. | Laço de repetição e multiplicação. | `python/`, `java/` e `javascript/` |
| Básico | Faça uma contagem regressiva de 10 até 0 e, ao final, mostre “Partiu!”. | Laço com contagem decrescente. | `python/` |
| Intermediário | Receba vários números e mostre a soma e a média. | Lista, laço e acumulador (uma variável que guarda uma soma parcial). | `python/` e `java/` |
| Intermediário | Procure um nome em uma lista e informe se ele foi encontrado. | Lista, comparação e busca item por item. | `python/`, `java/` e `javascript/` |

**Como testar seu código:**

1. Escolha um exemplo e anote o resultado que espera antes de executar.
2. Teste com valores comuns e com limites: por exemplo, zero, números negativos, valores iguais e uma lista vazia quando o exercício permitir.
3. Compare a saída do programa com a que você anotou.
4. Se estiver diferente, acompanhe os valores passo a passo e veja em qual instrução o resultado mudou.
5. Altere uma coisa por vez, execute novamente e guarde uma versão que funcionou antes de tentar melhorias.

Por exemplo, para par ou ímpar, teste `8` (esperado: par), `7` (ímpar) e `0` (par). Para comparar números, teste também dois valores iguais.

## 6. Boas práticas para quem está começando

- **Organize por assunto:** mantenha os exemplos de Python em `python/`, os de Java em `java/` e os de JavaScript em `javascript/`. Dê a cada arquivo um nome que explique o exercício, como `tabuada.py`.
- **Escolha nomes claros:** prefira `media_das_notas` a `x`. Uma **variável** com nome explicativo ajuda você e outras pessoas a entenderem o código.
- **Escreva commits que contem a mudança:** mensagens como `Adiciona exercício de tabuada` explicam melhor do que `alterações` ou `teste`. Um **commit** guarda um conjunto de mudanças no histórico.
- **Peça ajuda com contexto:** diga o que esperava, o que aconteceu, qual comando executou e qual mensagem de erro apareceu. Inclua o trecho relevante de código e os passos para reproduzir o problema. Nunca publique senhas, tokens ou dados pessoais.
- **Aprenda com as tentativas:** registre o que você descobriu, mas não precisa deixar cada rascunho no projeto principal. Pequenos passos são mais fáceis de revisar.
- **Monte um portfólio honesto:** um portfólio é uma coleção de projetos que mostra o que você sabe fazer. Explique o objetivo de cada exercício, o que você implementou e o que ainda está aprendendo. Se recebeu ajuda de uma pessoa, curso ou ferramenta de IA, reconheça essa ajuda e revise o código para conseguir explicá-lo.

Você não precisa saber tudo para começar a compartilhar seus estudos. Um projeto pequeno, claro e feito por você já mostra progresso.

# Guia-Prático-de-Lógica-de-Programação

### Visão Geral do Manual

O **Manual de Lógica de Programação e Git/GitHub para Iniciantes** foi concebido como um guia prático, progressivo e acessível para quem está dando os primeiros passos na tecnologia. Ele une dois pilares indispensáveis da formação em software:

1. **Fundamentos de lógica de programação:** como estruturar o raciocínio para resolver problemas reais antes mesmo de se preocupar com a sintaxe específica de uma linguagem.
2. **Controle de versão e colaboração:** como registrar a evolução do código com **Git** e publicar um portfólio organizado e legível no **GitHub**.

### Estrutura e Conteúdo Detalhado

| Seção / Pasta | Propósito no Manual | Principais Entregas |
|---|---|---|
| **Seção 1 — Boas-vindas** | Reduzir a barreira inicial de quem começa do zero e orientar o ritmo de estudo. | Diretrizes de estudo sem travar, mentalidade diante de erros e ordem recomendada de leitura. |
| **Seção 2 — Lógica Essencial** | Traduzir conceitos abstratos para situações cotidianas antes do código. | Algoritmo, entrada/processamento/saída, variáveis, tipos, operadores, condicionais, laços e funções. |
| **Seção 3 — Git e GitHub** | Ensinar o fluxo diário de versionamento com segurança e clareza. | Diferença entre Git e GitHub, criação de repositório, `clone`, `pull`, `add`, `commit`, `push` e solução de erros comuns. |
| **Seção 4 — Pastas `python/`, `java/`, `javascript/`** | Mostrar como a mesma lógica se aplica em três paradigmas e sintaxes populares. | Guias locais (`README.md` em cada pasta) e 6 exercícios resolvidos e comentados por linguagem. |
| **Seção 5 — Trilha de Exercícios** | Consolidar o aprendizado por meio da prática incremental e testes manuais. | Exercícios básicos e intermediários com critérios de teste e validação de casos de borda. |
| **Seção 6 — Boas Práticas** | Criar hábitos profissionais desde os primeiros códigos. | Nomenclatura clara, commits legíveis, como pedir ajuda com contexto e portfólio honesto. |

### Diferenciais Pedagógicos e Técnicos

- **Linguagem acolhedora e sem jargões soltos:** todo termo técnico é apresentado com explicação prática e analogia do dia a dia, evitando que o iniciante se sinta excluído por vocabulário avançado.
- **Comparação multilíngue real:** ao reunir **Python**, **Java** e **JavaScript** em torno dos mesmos seis problemas — soma e média, par ou ímpar, maior número, tabuada, contagem regressiva e busca em lista — o estudante percebe que **a lógica é universal**, enquanto a sintaxe muda conforme a linguagem.
- **Foco em validação e casos de borda:** os exemplos não mostram apenas o "caminho feliz"; eles incluem zero, empates, listas vazias e condições de parada para evitar loops infinitos e falhas silenciosas.
- **Organização pronta para portfólio:** cada pasta possui seu próprio `README.md` com instruções de execução, facilitando a navegação tanto de quem estuda quanto de quem avalia o repositório.

### Como Apresentar Este Projeto em Portfólio ou Entrega

Se você for apresentar este manual em um perfil profissional, LinkedIn, entrevista ou entrega de desafio, destaque estes pontos:

- **Problema que resolve:** ajuda iniciantes absolutos a superarem o bloqueio inicial de lógica e versionamento em um único lugar, com exemplos executáveis.
- **Abordagem didática:** combina teoria aplicada, analogias simples, execução passo a passo e exercícios graduais.
- **Qualidade de organização:** estrutura modular em pastas por linguagem, documentação específica por módulo e códigos comentados linha a linha.
