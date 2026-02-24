package br.com.aggxb.ecommerce.cli;

import br.com.aggxb.ecommerce.carrinho.ItemPedido;
import br.com.aggxb.ecommerce.carrinho.Pedido;
import br.com.aggxb.ecommerce.exceptions.EstoqueInsuficienteException;
import br.com.aggxb.ecommerce.produto.Produto;
import br.com.aggxb.ecommerce.produto.ProdutoDigital;
import br.com.aggxb.ecommerce.produto.ProdutoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuController {
    Scanner scanner = new Scanner(System.in);

    ProdutoRepository produtoRepository = new ProdutoRepository();
    Pedido pedido = new Pedido();

    String div = "-----------------------------------";

    // 1 - ver catálogo
    public void mostrarCatalogo() {
        for (Produto produto : produtoRepository.getListaProdutos()) {
            if (produto.getQuantidadeEmEstoque() > 0) {
                System.out.println(produto);
                System.out.println(div);
            }
        }
    }

    // 2 - adicionar ao carrinho
    public List<Produto> buscarProduto() {
        String nomeProdutoDesejado;
        List<Produto> produtosEncontrados = new ArrayList<>();

        System.out.println("Insira o nome do produto que você deseja: ");
        nomeProdutoDesejado = scanner.nextLine();

        for (Produto produto : produtoRepository.getListaProdutos()) {
            if (produto.getNome().toLowerCase().contains(nomeProdutoDesejado.toLowerCase())) {
                produtosEncontrados.add(produto);
            }
        }

        if (!produtosEncontrados.isEmpty()) {
            System.out.printf("Encontramos %d produto(s)%n", produtosEncontrados.size());
        } else {
            System.out.println("Nenhum produto encontrado...");
        }

        return produtosEncontrados;
    }

    public Produto selecionarProduto() {
        List<Produto> produtosEncontrados = buscarProduto();

        if (!produtosEncontrados.isEmpty()) {
            System.out.println(div);
            for (Produto produto : produtosEncontrados) {
                System.out.println(produto);
                System.out.println(div);
            }

            System.out.println("Insira o código do produto que você deseja adicionar ao carrinho: ");
            int codigoProdutoDesejado = Integer.parseInt(scanner.nextLine());

            for (Produto produto : produtosEncontrados) {
                if (produto.getCodigo() == codigoProdutoDesejado) {
                    System.out.println("Produto selecionado: " + produto.getNome());
                    System.out.println(div);
                    return produto;
                }
            }
            System.out.println("Código não existente nos produtos listados");
        }

        return null;
    }

    public void adicionarProdutoAoCarrinho() {
        Produto produtoSelecionado = selecionarProduto();

        if (produtoSelecionado != null) {
            System.out.println("Insira a quantidade desejada: ");
            int quantidadeDesejada = Integer.parseInt(scanner.nextLine());

            try {
                this.pedido.adicionarItem(produtoSelecionado, quantidadeDesejada);
                System.out.println(div);
                System.out.println("Produto adicionado ao carrinho");
            } catch (EstoqueInsuficienteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 3. ver carrinho
    public void mostrarCarrinho() {
        List<ItemPedido> listaProdutos = this.pedido.getListaProdutos();

        if (listaProdutos.isEmpty()) {
            System.out.println("Seu carrinho está vazio...");
        } else {
            for (ItemPedido itemPedido : listaProdutos) {
                String itemPedidoString = itemPedido.toString();
                System.out.println(itemPedidoString);

                if (itemPedido.equals(listaProdutos.getLast()))
                    System.out.println("-----------------------------------");
                else System.out.println("-----------------");
            }

            System.out.printf("Valor total: R$ %.2f%n", this.pedido.calcularValorTotal());
        }
    }

    // 4. finalizar compra
    public void finalizarCompra() {
        List<ItemPedido> listaProdutos = pedido.getListaProdutos();

        if (listaProdutos.isEmpty()) {
            System.out.println("Seu carrinho está vazio...");
        } else {
            System.out.println("Extrato da Compra");
            System.out.println(div);
            mostrarCarrinho();
            this.pedido.setPago(true);
            System.out.println(this.pedido.isPago());
            this.pedido.setId();
            System.out.println(div);
            System.out.printf("Pedido pago! O recibo da compra é %s \n", this.pedido.getId());

            for (ItemPedido itemPedido : listaProdutos) {
                if (itemPedido.getProduto() instanceof ProdutoDigital produto) {
                    produto.setLinkDownload();
                    System.out.println(div + div);
                    System.out.printf("O link para download de '%s' é %s\n", produto.getNome(), produto.getLinkDownload());
                }
            }

            System.out.println(div);
            this.pedido.limparCarrinho();
        }
    }

    public void iniciar() {
        int opcao;

        do {
            System.out.println(div);
            System.out.println("---------Aggxb E-Commerce----------");
            System.out.println(div);
            System.out.println("[1] Ver catálogo");
            System.out.println("[2] Adicionar ao carrinho");
            System.out.println("[3] Ver carrinho");
            System.out.println("[4] Finalizar compra");
            System.out.println("[5] Sair");
            System.out.println(div);
            System.out.print("Insira o número da opção desejada: ");
            opcao = Integer.parseInt(scanner.nextLine());
            System.out.println(div);

            switch (opcao) {
                case 1:
                    System.out.println("VER CATÁLOGO");
                    System.out.println(div);
                    mostrarCatalogo();
                    break;
                case 2:
                    System.out.println("ADICIONAR AO CARRINHO");
                    System.out.println(div);
                    adicionarProdutoAoCarrinho();
                    break;
                case 3:
                    System.out.println("VER CARRINHO");
                    System.out.println(div);
                    mostrarCarrinho();
                    break;
                case 4:
                    System.out.println("FINALIZAR COMPRA");
                    System.out.println(div);
                    finalizarCompra();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opção inválida. Selecione uma das opções presentes no menu");
                    break;
            }
        } while (opcao != 5 && !pedido.isPago());

        System.out.println("Obrigado, volte sempre!");
    }
}
