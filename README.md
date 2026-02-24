# 🛒 Motor de E-Commerce CLI (Java OOP Puro)

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Arquitetura MVC](https://img.shields.io/badge/Arquitetura-MVC-blue?style=for-the-badge)
![Status do Projeto](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)

## 📌 Sobre o Projeto
Este projeto é um motor de e-commerce desenvolvido inteiramente em **Java Puro**, rodando via Interface de Linha de Comando (CLI). O objetivo principal foi consolidar fundamentos avançados de Orientação a Objetos, Design de Software e Separação de Camadas, construindo uma arquitetura robusta e escalável.

## ⚙️ Arquitetura e Padrões de Projeto Aplicados

O código foi desenhado para ser limpo, coeso e altamente desacoplado. Os seguintes conceitos e padrões foram aplicados:

* **Separação de Camadas (MVC adaptado):**
    * `MenuController`: Única classe responsável por I/O (Scanner, System.out).
    * `ProdutoRepository`: Camada de acesso a dados (banco de dados em memória) blindada contra modificações externas.
    * `Domínio`: Classes de negócio (`Pedido`, `Produto`, `ItemPedido`) limpas de qualquer dependência visual.
* **Princípio de Responsabilidade Única (SRP):** Cada classe possui um escopo de atuação estrito. O produto gerencia seu próprio estoque, enquanto o pedido orquestra a adição de itens.
* **Interfaces e Polimorfismo:** Implementação de contratos (`Taxavel`, `Precificavel`) para garantir que o comportamento de precificação seja genérico, permitindo escalar o sistema para serviços e outros tipos de produtos sem alterar o motor principal.
* **Encapsulamento Avançado:** Uso de `Collections.unmodifiableList()` para proteger os dados do repositório contra mutações indesejadas pelo Controlador.
* **Tratamento de Exceções Customizado:** Criação de `EstoqueInsuficienteException` e `CategoriaInexistenteException` para validar regras de negócio no Domínio e capturá-las amigavelmente na borda (Controller).

## 🚀 Funcionalidades

1. **Ver Catálogo:** Listagem dinâmica dos produtos disponíveis (com regra de *Soft Delete* para omitir itens sem estoque).
2. **Adicionar ao Carrinho:** Funil de busca flexível (por nome de texto livre) e seleção segura por Código de Identificação.
3. **Ver Carrinho:** Extrato em tempo real dos itens selecionados, exibindo cálculos polimórficos de subtotal e taxas adicionais.
4. **Finalizar Compra:** Orquestração de checkout, mudança de status de pagamento, geração condicional de Links de Download (para produtos digitais) e renovação da sessão para uma nova compra.

## 💻 Tecnologias e Recursos do Java Utilizados

* **Java 21:** Utilização de *Pattern Matching for instanceof* (`if (obj instanceof ProdutoDigital produto)`).
* **Coleções (Collections Framework):** Uso intensivo de `List` e `ArrayList` para composição do carrinho e armazenamento.
* **Enums:** Tipagem forte para categorias de produto, utilizando o padrão *Static Factory Method* (`CategoriaProduto.fromNome(String)`).
* **Herança e Classes Abstratas:** Classe base `Produto` delegando implementações de regras de negócio específicas para `ProdutoFisico` (cálculo de frete) e `ProdutoDigital` (taxa de download por tamanho em MB).

## 🛠️ Como Executar

1. Clone este repositório: `git clone https://github.com/aggxb/e-commerce-java.git`
2. Abra o projeto na sua IDE de preferência (IntelliJ IDEA, Eclipse, VSCode).
3. Navegue até o pacote `br.com.aggxb.ecommerce.principal`.
4. Execute o método `main` da classe `Principal`.
5. Interaja com o menu pelo terminal!