package org.controle.estoque.acai.da.fiona.exception;

public class ProdutoJaExistenteException extends RuntimeException {

	public ProdutoJaExistenteException(int id) {
        super("Produto com ID " + id + " já existente.");
    }
}
