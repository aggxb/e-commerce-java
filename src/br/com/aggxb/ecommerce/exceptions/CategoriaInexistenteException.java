package br.com.aggxb.ecommerce.exceptions;

public class CategoriaInexistenteException extends RuntimeException {
    public CategoriaInexistenteException() {
        super("Categoria inexistente");
    }

    public CategoriaInexistenteException(String message) {
        super(message);
    }
}
