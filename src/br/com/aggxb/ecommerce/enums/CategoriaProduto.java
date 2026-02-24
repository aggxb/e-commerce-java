
package br.com.aggxb.ecommerce.enums;

import br.com.aggxb.ecommerce.exceptions.CategoriaInexistenteException;

public enum CategoriaProduto {
    ENTRETENIMENTO(1, "Entretenimento"),
    EDUCACAO(2, "Educação"),
    PARA_CASA(3, "Para casa");

    private final int CODIGO;
    private final String NOME;

    CategoriaProduto(int codigo, String nome) {
        this.CODIGO = codigo;
        this.NOME = nome;
    }

    public int getCodigo() {
        return CODIGO;
    }

    public String getNome() {
        return NOME;
    }

    public static CategoriaProduto fromNome(String nome) {
        for (CategoriaProduto categoriaProduto : values()) {
            if (categoriaProduto.NOME.equals(nome)) return categoriaProduto;
        }

        throw new CategoriaInexistenteException("A categoria '%s' não existe".formatted(nome));
    }
}