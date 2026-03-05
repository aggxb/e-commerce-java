package br.com.aggxb.ecommerce.carrinho;

import br.com.aggxb.ecommerce.produto.Produto;

public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public double calcularSubTotal() {
        return this.produto.calcularValorTotal() * quantidade;
    }

    @Override
    public String toString() {
        return "Produto: %s".formatted(this.produto.getNome()) +
                "\nQuantidade: %s".formatted(this.quantidade) +
                "\nSubtotal: R$ %.2f".formatted(this.calcularSubTotal());
    }
}
