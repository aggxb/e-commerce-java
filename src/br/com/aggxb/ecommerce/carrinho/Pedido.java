package br.com.aggxb.ecommerce.carrinho;

import br.com.aggxb.ecommerce.produto.Produto;
import br.com.aggxb.ecommerce.utils.Precificavel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Pedido implements Precificavel {
    private String id;
    private boolean pago;
    private List<ItemPedido> listaProdutos = new ArrayList<>();

    public Pedido() {
        this.pago = false;
    }

    public void setId() {
        Random random = new Random();
        this.id = "PED%d".formatted(random.nextInt(1000000) * this.listaProdutos.size());
    }

    public String getId() {
        return id;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }

    public boolean isPago() {
        return pago;
    }

    public List<ItemPedido> getListaProdutos() {
        return listaProdutos;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        produto.subtrairEstoque(quantidade);

        for (ItemPedido itemPedido : this.listaProdutos) {
            if (itemPedido.getProduto().equals(produto)) {
                itemPedido.setQuantidade(itemPedido.getQuantidade() + quantidade);
                return;
            }
        }

        ItemPedido itemPedido = new ItemPedido(produto, quantidade);
        this.listaProdutos.add(itemPedido);
    }


    public void limparCarrinho() {
        this.listaProdutos.clear();
    }

    @Override
    public double calcularValorTotal() {
        double total = 0;

        for (ItemPedido itemPedido : listaProdutos) {
            total += itemPedido.calcularSubTotal();
        }

        return total;
    }
}
