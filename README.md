# Loja de Games

Aplicação em Java com interface gráfica (Swing) para gerenciar os produtos de uma loja de games: **cadastrar**, **alterar** e **excluir** registros, com os dados salvos em um arquivo **JSON**.

**Disciplina:** Paradigmas de Programação - 3ª Avaliação
**Instituição:** Universidade Federal do Maranhão (UFMA)
**Discente: João Emanuel de Aliano Ribeiro** 
**IDE utilizada:** IntelliJ IDEA

---

## 1. Explicação do programa

O sistema controla o estoque de uma loja de games. Existem três tipos de produto:

| Tipo | Informação extra | Preço final |
|---|---|---|
| **Jogo** | Plataforma (ex: PS5, Switch, PC) | Preço com 10% de desconto |
| **Console** | Marca (ex: Sony, Microsoft, Nintendo) | Preço com 5% a mais (garantia) |
| **Acessório** | Console compatível (ex: PS5) | Igual ao preço |

> As porcentagens do preço final são regras definidas pelo autor do trabalho, apenas para demonstrar o polimorfismo. Não representam uma regra real de loja.

Todo produto também tem **nome**, **preço** e **estoque**.

Na tela, o usuário preenche os campos e usa os botões para gerenciar os produtos. A tabela mostra todos os produtos cadastrados, incluindo o **preço final** calculado de cada um. Ao escolher o tipo na caixa de seleção, o texto ao lado do último campo muda sozinho (**Plataforma:**, **Marca:** ou **Console compatível:**).

Os dados são salvos no arquivo `loja.json` a cada cadastro, alteração ou exclusão, e são carregados automaticamente quando o programa abre. Assim, nada se perde ao fechar o programa.

---

## 2. Requisitos da atividade e onde estão

| Requisito | Como foi atendido |
|---|---|
| Interface gráfica com `java.swing` | Classe `JanelaLoja`, escrita à mão, usando `JFrame`, `JTable`, `JTextField`, `JComboBox`, `JLabel`, `JButton` e `JOptionPane` (pacote `javax.swing`) |
| Cadastro, alteração e exclusão | Métodos `cadastrar()`, `alterar()` e `excluir()` da `JanelaLoja` |
| Uso de Collections | `ArrayList<Produto>` na `JanelaLoja` (e também no `ArquivoJSON`) |
| Uso de herança | `Jogo`, `Console` e `Acessorio` herdam de `Produto` (`extends Produto`) |
| Uso de polimorfismo (sem contar `toString`) | Métodos abstratos `calcularPrecoFinal()`, `getTipo()` e `getExtra()`, reescritos em cada classe filha |
| Armazenamento permanente | Arquivo `loja.json`, gravado e lido pela classe `ArquivoJSON` |
| Não usar NetBeans | Projeto feito no IntelliJ IDEA |

---

## 3. Estrutura do projeto

```
LOJA GAMES/
├── README.md
└── src/
    ├── Main.java
    ├── JanelaLoja.java
    ├── Produto.java
    ├── Jogo.java
    ├── Console.java
    ├── Acessorio.java
    └── ArquivoJSON.java
```

O arquivo `loja.json` é criado automaticamente na pasta do projeto depois do primeiro cadastro.

| Classe | Função |
|---|---|
| `Main` | Ponto de entrada. Cria e mostra a janela. |
| `JanelaLoja` | Interface gráfica. Guarda a lista de produtos e trata os cliques dos botões. |
| `Produto` | Classe mãe **abstrata**. Tem nome, preço e estoque, e três métodos abstratos. |
| `Jogo` | Filha de `Produto`. Tem plataforma. |
| `Console` | Filha de `Produto`. Tem marca. |
| `Acessorio` | Filha de `Produto`. Tem o console compatível. |
| `ArquivoJSON` | Salva a lista no `loja.json` e lê de volta. |

### Diagrama de classes

```
                  Main
                   |
                   v
              JanelaLoja ------> ArquivoJSON ------> loja.json
                   |
                   v
        ArrayList<Produto>
                   |
                   v
         Produto (abstract)
         /        |        \
      Jogo     Console   Acessorio
```

---

## 4. Herança e polimorfismo

### Herança

`Produto` é uma classe abstrata com os dados que todo produto tem. As três classes filhas usam `extends` para aproveitar esses dados e acrescentam só o que é específico delas:

```java
public class Jogo extends Produto {
    private String plataforma;

    public Jogo(String nome, double preco, int estoque, String plataforma){
        super(nome, preco, estoque);
        this.plataforma = plataforma;
    }
    ...
}
```

### Polimorfismo

`Produto` declara três métodos abstratos, sem código:

```java
public abstract double calcularPrecoFinal();
public abstract String getTipo();
public abstract String getExtra();
```

Cada filha escreve a sua versão. Por exemplo, o cálculo do preço final:

```java
// Jogo
return preco * 0.90;   // 10% de desconto

// Console
return preco * 1.05;   // 5% a mais

// Acessorio
return preco;          // sem mudança
```

A `JanelaLoja` trabalha sempre com a classe `Produto`, sem saber se o objeto é um `Jogo`, `Console` ou `Acessorio`. Ao percorrer a lista, ela chama o mesmo método em todos, e o Java executa a versão correta de cada um:

```java
for (Produto p : produtos) {
    String precoFinal = String.format("R$ %.2f", p.calcularPrecoFinal());
    ...
}
```

O `ArquivoJSON` usa a mesma ideia: chama `p.getTipo()` e `p.getExtra()` para gravar qualquer produto, sem se preocupar com o tipo real.

---

## 5. Collections

Todos os produtos ficam em uma lista do tipo `ArrayList<Produto>`, declarada na `JanelaLoja`. Como `Jogo`, `Console` e `Acessorio` são `Produto`, a mesma lista guarda os três tipos juntos.

| Operação | Método da lista |
|---|---|
| Cadastrar | `produtos.add(novo)` |
| Alterar | `produtos.set(posicao, novo)` |
| Excluir | `produtos.remove(posicao)` |
| Consultar | `produtos.get(posicao)` e `for (Produto p : produtos)` |

---

## 6. Armazenamento em JSON

Os produtos são gravados no arquivo `loja.json`, **uma linha por produto**. O arquivo é escrito e lido pelo próprio programa, sem bibliotecas externas.

Exemplo do conteúdo:

```json
[
  {"tipo":"Jogo","nome":"Zelda","preco":299.9,"estoque":5,"extra":"Switch"},
  {"tipo":"Console","nome":"PS5","preco":3999.0,"estoque":2,"extra":"Sony"},
  {"tipo":"Acessorio","nome":"Controle DualSense","preco":449.9,"estoque":10,"extra":"PS5"}
]
```

O campo `extra` guarda a plataforma (Jogo), a marca (Console) ou o console compatível (Acessório).

- **Salvar** (`ArquivoJSON.salvar`): percorre a lista e monta uma linha de texto para cada produto. É chamado depois de cadastrar, alterar ou excluir.
- **Carregar** (`ArquivoJSON.carregar`): lê o arquivo linha por linha, corta cada linha nas aspas com `split` e usa o campo `tipo` para decidir se cria um `Jogo`, `Console` ou `Acessorio`. É chamado quando a janela abre.
- Se o arquivo não existir (primeira execução), o programa começa com a lista vazia.
- Aspas e barras invertidas digitadas nos textos são removidas antes de gravar, para não quebrar o arquivo.

---

## 7. Interface gráfica

A janela (`JanelaLoja`) é uma `JFrame` dividida em três partes:

- **Topo:** formulário com tipo, nome, preço, estoque e o campo extra.
- **Centro:** tabela (`JTable`) com os produtos. As colunas são Tipo, Nome, Preço, Estoque, Preço final e Extra.
- **Embaixo:** botões.

| Botão | O que faz |
|---|---|
| **Cadastrar** | Cria um produto novo com os dados dos campos. |
| **Carregar selecionado** | Passa os dados da linha selecionada na tabela para os campos. |
| **Alterar** | Troca o produto selecionado pelos dados dos campos. |
| **Excluir** | Remove o produto selecionado, depois de pedir confirmação. |
| **Limpar campos** | Esvazia o formulário. |

Os botões e a caixa de tipo usam `ActionListener`: ao clicar, o Java chama o método `actionPerformed`, que decide qual ação executar.

**Validações:** o programa avisa com uma janela (`JOptionPane`) quando algum campo está vazio, quando preço ou estoque não são números, quando são negativos, ou quando nenhuma linha foi selecionada para alterar ou excluir.

---

## 8. Como executar

1. Abra o IntelliJ IDEA e crie um projeto Java (sem Maven e sem Gradle), ou abra o projeto entregue.
2. Confira se os 7 arquivos `.java` estão na pasta `src`.
3. Abra o arquivo `Main.java` e clique no triângulo verde ao lado do método `main`.
4. A janela **Loja de Games** abre. O arquivo `loja.json` aparece na pasta do projeto depois do primeiro cadastro.

Se o IntelliJ reclamar do JDK, vá em **File > Project Structure > Project** e escolha o JDK instalado no computador.

## 9. Como usar

1. Escolha o **tipo** (Jogo, Console ou Acessorio) e preencha nome, preço, estoque e o campo extra. Clique em **Cadastrar**.
2. Para alterar: clique em uma linha da tabela, clique em **Carregar selecionado**, mude os campos e clique em **Alterar**.
3. Para excluir: clique em uma linha da tabela e clique em **Excluir**.
4. Feche e abra o programa de novo: os produtos continuam na tabela, porque foram salvos no `loja.json`.
