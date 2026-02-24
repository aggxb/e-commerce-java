package br.com.aggxb.ecommerce.produto;

public class ProdutoFisico extends Produto {
    private static final double TAXA_FRETE = 2.75;
    private double peso;
    private double frete;

    public ProdutoFisico(int codigo, String nome, double preco, String categoriaProdutoNome, int quantidadeEmEstoque, double peso) {
        super(codigo, nome, preco, categoriaProdutoNome, quantidadeEmEstoque);
        this.peso = peso;
        this.frete = calcularCustoAdicional();
    }

    @Override
    public double calcularCustoAdicional() {
        return this.peso * TAXA_FRETE;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nPeso: " + peso + "kg" +
                "\nFrete: R$ " + frete;
    }
}
