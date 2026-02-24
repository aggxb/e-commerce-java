package br.com.aggxb.ecommerce.produto;

public class ProdutoDigital extends Produto {
    private static final double TAXA_DOWNLOAD = 0.0025;
    private final double tamanho;
    private String linkDownload;
    private double taxaDownload;

    public ProdutoDigital(int codigo, String nome, double preco, String categoriaProdutoNome, int quantidadeEmEstoque, double tamanho) {
        super(codigo, nome, preco, categoriaProdutoNome, quantidadeEmEstoque);
        this.tamanho = tamanho;
        this.taxaDownload = calcularCustoAdicional();
    }

    public void setLinkDownload() {
        this.linkDownload = "download-%s-%s.com".formatted(this.getNome().replace(" ", ""), this.getCategoriaProduto().getNome()).toLowerCase();
    }

    public String getLinkDownload() {
        return linkDownload;
    }

    @Override
    public double calcularCustoAdicional() {
        if (this.tamanho >= 1024) {
            return this.tamanho * TAXA_DOWNLOAD;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTamanho: " + tamanho + "MB" +
                "\nTaxa para download: R$ " + taxaDownload;
    }
}
