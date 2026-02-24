package br.com.aggxb.ecommerce.produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProdutoRepository {
    private static List<Produto> listaProdutos = new ArrayList<>();

    static {
        ProdutoFisico livroJava = new ProdutoFisico(1, "Livro Core Java", 150.00, "Educação", 10, 0.8);
        ProdutoFisico cadeiraGamer = new ProdutoFisico(3, "Cadeira Gamer", 850.00, "Para casa", 5, 15.5);
        ProdutoFisico consoleVideogame = new ProdutoFisico(5, "Console Xbox", 2500.00, "Entretenimento", 1, 3.2);

        ProdutoDigital ebookArquitetura = new ProdutoDigital(2, "E-book Clean Code", 89.90, "Educação", 999, 15.5);
        ProdutoDigital cursoSpringBoot = new ProdutoDigital(4, "Curso Spring Boot", 299.00, "Educação", 999, 2500.0);
        ProdutoDigital jogoRpg = new ProdutoDigital(6, "Jogo RPG Fantasia", 199.90, "Entretenimento", 999, 1536.0);

        listaProdutos.add(livroJava);
        listaProdutos.add(cadeiraGamer);
        listaProdutos.add(consoleVideogame);
        listaProdutos.add(ebookArquitetura);
        listaProdutos.add(cursoSpringBoot);
        listaProdutos.add(jogoRpg);
    }

    public List<Produto> getListaProdutos() {
        return Collections.unmodifiableList(listaProdutos);
    }
}
