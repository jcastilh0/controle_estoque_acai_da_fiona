# Sistema de Controle de Estoque

## Sobre o Projeto

Este projeto foi desenvolvido como parte da disciplina de Projeto Integrador IV-A, com o objetivo de aplicar conceitos de desenvolvimento em Java, testes automatizados com JUnit 5 e controle de versão utilizando Git e GitHub.

O sistema permite realizar o gerenciamento básico de estoque de produtos, possibilitando o cadastro, consulta e movimentação de itens armazenados.

---

## Funcionalidades

* Cadastro de produtos
* Consulta de produtos cadastrados
* Adição de estoque
* Remoção de estoque
* Listagem completa do estoque
* Controle de unidade de medida dos produtos
* Tratamento de exceções para operações inválidas

---

## Estrutura do Projeto

```text
src
├── main
│   └── java
│       ├── application
│       │   └── EstoqueService.java
│       │
│       ├── domain
│       │   └── model
│       │       ├── Produto.java
│       │       └── UnidadeMedida.java
│       │
│       ├── exception
│       │   ├── EstoqueInsuficienteException.java
│       │   ├── ProdutoJaExistenteException.java
│       │   └── ProdutoNaoEncontradoException.java
│       │
│       └── Main.java
│
└── test
    └── java
        ├── application
        │   └── EstoqueServiceTest.java
        │
        └── domain
            └── model
                └── ProdutoTest.java
```

---

## Tecnologias Utilizadas

* Java
* JUnit 5
* Maven
* Git
* GitHub
* IntelliJ IDEA

---

## Regras de Negócio

### Cadastro de Produto

* Não é permitido cadastrar dois produtos com o mesmo ID.
* Caso o ID já exista, é lançada a exceção:

  * `ProdutoJaExistenteException`

### Adição de Estoque

* O produto deve existir previamente.
* Caso não exista:

  * `ProdutoNaoEncontradoException`

### Remoção de Estoque

* O produto deve existir previamente.
* Não é permitido remover quantidade superior ao estoque disponível.
* Caso o estoque seja insuficiente:

  * `EstoqueInsuficienteException`

### Consulta de Produto

* O produto deve existir.
* Caso contrário:

  * `ProdutoNaoEncontradoException`

---

## Unidades de Medida Disponíveis

Os produtos podem ser cadastrados utilizando as seguintes unidades de medida:

* UNIDADE
* KG
* G
* LITRO
* ML
* CAIXA
* FARDO

---

## Testes Automatizados

O projeto possui testes automatizados desenvolvidos com JUnit 5 para validar os comportamentos esperados do sistema.

### Testes da Classe EstoqueService

#### Cenários de Sucesso

* Cadastro de produto
* Consulta de produto
* Adição de estoque
* Remoção de estoque
* Listagem de produtos

#### Cenários de Falha

* Cadastro de produto com ID já existente
* Consulta de produto inexistente
* Adição de estoque para produto inexistente
* Remoção de estoque para produto inexistente
* Remoção de quantidade superior ao estoque disponível

### Testes da Classe Produto

* Criação correta do objeto
* Validação dos atributos
* Alteração da quantidade em estoque
* Consulta da unidade de medida

---

## Controle de Versão

Durante o desenvolvimento foram utilizadas branches de funcionalidade para simular um fluxo de trabalho colaborativo.

Exemplo de branches utilizadas:

```text
main
├── feature/cadastro-produto
├── feature/adicionar-estoque
├── feature/menu-gerenciamento-estoque
├── feature/adiciona-unidade-medida-produto
└── feature/testes-junit
```

Após a conclusão de cada funcionalidade, foi realizado o merge para a branch principal.

---

## Como Executar o Projeto

1. Clonar o repositório:

```bash
git clone https://github.com/jcastilh0/controle_estoque_acai_da_fiona.git
```

2. Acessar a pasta do projeto:

```bash
cd controle_estoque_acai_da_fiona
```

3. Executar a aplicação pela classe:

```text
Main.java
```

---

## Como Executar os Testes

Pelo Maven:

```bash
mvn test
```

Ou diretamente pela IDE utilizando a suíte de testes do JUnit 5.

---

## Autora

Júlia Castilho e Liandra Cândido

Projeto desenvolvido para fins acadêmicos na disciplina de Projeto Integrador, aplicando conceitos de Programação Orientada a Objetos, Testes Automatizados e Controle de Versão.
