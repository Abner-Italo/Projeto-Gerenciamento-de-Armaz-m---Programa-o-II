
<div align="center">

# 📦 Projeto Armazém

### Sistema de Gerenciamento de Armazém

Desenvolvido para a disciplina de **Programação 2** — Engenharia de Computação | CESUPA

<br>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-3776AB?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![POO](https://img.shields.io/badge/POO-Orientação_a_Objetos-6A5ACD?style=for-the-badge)

</div>

---

## 📖 Sobre o projeto

O **Projeto Armazém** é um sistema de gerenciamento de estoque e pedidos desenvolvido em Java, utilizando JavaFX para a construção da interface gráfica.

A aplicação permite a interação entre dois tipos de usuários:

- 🏭 **Gerente do Armazém:** responsável pelo gerenciamento de armazéns, produtos e estoque.
- 🛒 **Cliente:** responsável por consultar produtos disponíveis e realizar pedidos.

O projeto foi desenvolvido aplicando conceitos fundamentais de **Programação Orientada a Objetos (POO)**.

---

## ⚙️ Funcionalidades

<table>
<tr>
<td width="50%" valign="top">

### 🏭 Gerente do Armazém

- Cadastro e edição de armazéns.
- Cadastro de produtos.
- Edição e remoção de produtos.
- Reabastecimento de estoque.
- Controle de validade de produtos perecíveis.
- Alertas de estoque baixo e produtos vencidos.
- Monitoramento da capacidade do armazém.
- Salvamento das alterações realizadas.

</td>
<td width="50%" valign="top">

### 🛒 Cliente

- Visualização dos armazéns cadastrados.
- Consulta de produtos disponíveis.
- Montagem de pedidos personalizados.
- Controle de quantidades dos produtos.
- Cálculo automático do valor total.
- Estimativa do tempo de espera.
- Finalização de pedidos.
- Atualização automática do estoque.

</td>
</tr>
</table>

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Aplicação |
|:---:|---|
| ☕ Java | Linguagem de programação |
| 🎨 JavaFX | Desenvolvimento da interface gráfica |
| 📦 Maven | Gerenciamento de dependências e execução |
| 🧩 POO | Organização e estruturação do sistema |

### Requisitos

- JDK 17 ou superior.
- Maven 3.8 ou superior.
- Conexão com a internet na primeira execução para baixar as dependências.

---

## 🚀 Como executar o projeto

**1. Clone o repositório**

```bash
git clone <url-do-repositorio>
```

**2. Entre na pasta do projeto**

```bash
cd armazem
```

**3. Execute a aplicação**

```bash
mvn clean javafx:run
```

**4. Acesse o sistema**

Na tela de login, escolha o perfil desejado, informe nome, e-mail e senha e realize o cadastro. Em seguida, clique em **Entrar**.

> 💡 Também é possível importar o projeto em uma IDE compatível com Maven, como IntelliJ IDEA, Eclipse ou VS Code.

---

## 📁 Estrutura do projeto

```text
armazem/
│
├── pom.xml
├── README.md
│
└── src/
    └── main/
        └── java/
            │
            ├── modelo/
            │   ├── Usuario
            │   ├── Cliente
            │   ├── GerenteArmazem
            │   ├── Produto
            │   ├── ProdutoPerecivel
            │   ├── Alimento
            │   ├── Bebida
            │   ├── Eletronico
            │   ├── Armazem
            │   ├── Endereco
            │   ├── Pedido
            │   ├── ItemPedido
            │   ├── StatusPedido
            │   ├── Fragil
            │   ├── GerenciavelEstoque
            │   ├── Persistivel
            │   ├── Repositorio
            │   └── Validacao
            │
            └── ui/
                ├── App
                ├── LoginController
                ├── GerenteController
                ├── ClienteController
                ├── Alertas
                └── Util
```

---

## 🧠 Conceitos de Programação Orientada a Objetos

O desenvolvimento do sistema utiliza diversos conceitos de POO:

| Conceito | Aplicação |
|---|---|
| **Encapsulamento** | Atributos privados e validação de dados. |
| **Herança** | Especialização de produtos e usuários. |
| **Polimorfismo** | Sobrescrita de métodos nas classes derivadas. |
| **Abstração** | Classes abstratas `Usuario`, `Produto` e `ProdutoPerecivel`. |
| **Sobrecarga** | Construtores e métodos com diferentes parâmetros. |
| **Interfaces** | `Fragil`, `GerenciavelEstoque` e `Persistivel`. |
| **Composição** | Relação entre `Armazem` e `Endereco`, e entre `Pedido` e `ItemPedido`. |
| **Agregação** | Relacionamento entre entidades do sistema. |
| **Coleções** | Utilização de `ArrayList` para armazenar objetos. |
| **Casting** | Upcasting, downcasting e utilização de `instanceof`. |

---

## 👥 Equipe de desenvolvimento

<div align="center">

| Integrante |
|:---:|
| Abner Italo |
| Jose Martins |
| Jean Yves |

</div>

---

<div align="center">

### 🎓 Projeto acadêmico

**Programação 2 — Engenharia de Computação**

**Centro Universitário do Estado do Pará (CESUPA)**

Professor orientador: **Pedro Girotto**

<br>

*Desenvolvido com ☕ Java e dedicação.*

</div>
