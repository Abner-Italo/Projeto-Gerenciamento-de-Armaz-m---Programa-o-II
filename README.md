```markdown
# 📦 Projeto Armazém

Sistema de **gestão de armazém** desenvolvido para a disciplina **Programação 2**, do curso de Engenharia de Computação do **Centro Universitário do Estado do Pará (CESUPA)**, sob orientação do professor **Pedro Girotto**.

O sistema permite que dois tipos de usuários — **Gerente do Armazém** e **Cliente** — interajam com um controle simplificado de estoque e pedidos. A aplicação utiliza **JavaFX** e aplica conceitos de **Programação Orientada a Objetos (POO)**.

---

## 👥 Equipe

- **Abner Italo**
- **Jose Martins**
- **Jean Yves**

---

## 🛠️ Tecnologias e requisitos

- **Java:** JDK 17 ou superior
- **Maven:** 3.8 ou superior
- **JavaFX:** Interface gráfica
- **POO:** Estruturação e organização do código

> **Importante:** É necessária conexão com a internet na primeira execução para que o Maven baixe as dependências do JavaFX.

---

## 🚀 Como executar

### 1. Clonar o repositório

    git clone <url-do-repositorio>
    cd armazem

### 2. Executar o projeto

    mvn clean javafx:run

### 3. Acessar o sistema

Na tela de login, escolha o perfil, informe **nome, e-mail e senha** e clique em **Cadastrar**. Em seguida, clique em **Entrar**.

### Executando pela IDE

- **IntelliJ IDEA / Eclipse / VS Code:** importe o projeto como Maven e execute a classe `ui.App` ou utilize a meta `javafx:run`.
- Caso ocorram erros relacionados aos módulos JavaFX, prefira executar pela meta Maven `javafx:run`.

---

## ⚙️ Funcionalidades

### 🏭 Gerente do Armazém

- **Cadastro e edição de armazéns**, incluindo nome, endereço e capacidade máxima.
- **Cadastro de produtos** dos tipos Alimento, Bebida e Eletrônico.
- **Edição, remoção e reabastecimento** de produtos.
- **Controle de validade** para produtos perecíveis.
- **Alertas visuais** para produtos vencidos e estoque baixo.
- **Monitoramento da ocupação** do armazém (peso ocupado, capacidade e espaço disponível).
- **Salvamento das alterações** realizadas.

### 🛒 Cliente

- Visualização dos armazéns cadastrados.
- Consulta dos produtos disponíveis em cada armazém.
- **Montagem de pedidos** com quantidades personalizadas.
- Soma automática de quantidades ao adicionar um produto já existente no pedido.
- **Exibição do valor total** e do tempo estimado de espera.
- **Finalização de pedidos** com baixa automática no estoque.

---

## 📁 Estrutura do projeto

    armazem/
    ├── pom.xml
    ├── README.md
    └── src/main/java/
        ├── modelo/              # Regras de negócio
        │   ├── Usuario, Cliente, GerenteArmazem
        │   ├── Produto, ProdutoPerecivel, Alimento, Bebida, Eletronico
        │   ├── Armazem, Endereco, Pedido, ItemPedido, StatusPedido
        │   ├── Fragil, GerenciavelEstoque, Persistivel
        │   ├── Repositorio
        │   └── Validacao
        │
        └── ui/                  # Interface gráfica JavaFX
            ├── App
            ├── LoginController
            ├── GerenteController
            ├── ClienteController
            ├── Alertas
            └── Util

---

## 🧠 Conceitos de POO aplicados

| **Conceito** | **Aplicação no projeto** |
|---|---|
| **Encapsulamento e validação** | Atributos privados; setters e construtores validam via `Validacao` (RN01) |
| **Sobrecarga de construtores** | Construtores padrão e parametrizados nas classes concretas |
| **Herança multinível** | `Produto` → `ProdutoPerecivel` → `Alimento` / `Bebida` |
| **Classes abstratas** | `Usuario`, `Produto`, `ProdutoPerecivel` |
| **Reuso da superclasse** | Uso de `super(...)` e `super.exibirDetalhes()` |
| **Polimorfismo** | Sobrescrita de `calcularTaxaManuseio()`, `exibirDetalhes()` e `isVencido()` |
| **Sobrecarga de método** | `reabastecer(int)` e `reabastecer(int, LocalDate)` |
| **Upcast, downcast e `instanceof`** | Listas de `Produto` e `Usuario` |
| **Interfaces** | `Fragil`, `GerenciavelEstoque` e `Persistivel` |
| **Composição** | `Armazem` cria seu `Endereco`; `Pedido` cria sua lista de `ItemPedido` |
| **Agregação** | Relações entre `Armazem`, `Produto`, `Pedido`, `Cliente` e `GerenteArmazem` |
| **Coleções** | Uso de `ArrayList` para produtos, itens, armazéns, usuários e pedidos |

---

**Projeto acadêmico — Programação 2 | CESUPA**
```
