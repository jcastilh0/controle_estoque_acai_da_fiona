package org.controle.estoque.acai.da.fiona.domain.model;

public class Produto {

	private int id;
	private String nome;
	private int quantidade;
	private UnidadeMedida unidadeMedida;

	public Produto(int id, String nome, int quantidade, UnidadeMedida unidadeMedida) {
		this.id = id;
		this.nome = nome;
		this.quantidade = quantidade;
		this.unidadeMedida = unidadeMedida;
	}

	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public UnidadeMedida getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

}
