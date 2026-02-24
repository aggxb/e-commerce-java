package br.com.aggxb.ecommerce.exceptions;

public class EstoqueInsuficienteException extends RuntimeException {
    public EstoqueInsuficienteException() {
        super("Estoque insuficiente");
    }

    public EstoqueInsuficienteException(String message) {
        super(message);
    }
}
