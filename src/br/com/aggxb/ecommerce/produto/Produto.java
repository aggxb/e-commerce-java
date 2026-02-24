package br.com.aggxb.ecommerce.produto;

import br.com.aggxb.ecommerce.utils.Precificavel;
import br.com.aggxb.ecommerce.utils.Taxavel;
import br.com.aggxb.ecommerce.enums.CategoriaProduto;
import br.com.aggxb.ecommerce.exceptions.EstoqueInsuficienteException;

public abstract class Produto implements Taxavel, Precificavel {
    private int codigo;
    private String nome;
    private double preco;
    private CategoriaProduto categoriaProduto;
    private int quantidadeEmEstoque;

    public Produto(int codigo, String nome, double preco, String categoriaProdutoNome, int quantidadeEmEstoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.categoriaProduto = CategoriaProduto.fromNome(categoriaProdutoNome);
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public CategoriaProduto getCategoriaProduto() {
        return categoriaProduto;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void subtrairEstoque(int quantidade) {
        if (quantidadeEmEstoque >= quantidade) {
            quantidadeEmEstoque -= quantidade;
        } else {
            throw new EstoqueInsuficienteException("%s sem essa quantidade em estoque no momento".formatted(this.nome));
        }
    }

    @Override
    public double calcularValorTotal() {
        return this.getPreco() + this.calcularCustoAdicional();
    }

    @Override
    public String toString() {
        return "PRODUTO " +
                "\nCódigo: " + codigo +
                "\nNome: '" + nome + '\'' +
                "\nPreço: R$ " + preco +
                "\nCategoria: " + categoriaProduto.getNome() +
                "\nQuantidade em estoque: " + quantidadeEmEstoque;

    }
}
