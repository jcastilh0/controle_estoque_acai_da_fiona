package org.controle.estoque.acai.da.fiona.exception;

public class EstoqueInsuficienteException extends RuntimeException {

    public EstoqueInsuficienteException(int id) {
        super("Estoque insuficiente para o produto de ID " + id + ".");
    }
}