package org.controle.estoque.acai.da.fiona.application;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.controle.estoque.acai.da.fiona.domain.model.Produto;
import org.controle.estoque.acai.da.fiona.domain.model.UnidadeMedida;
import org.controle.estoque.acai.da.fiona.exception.EstoqueInsuficienteException;
import org.controle.estoque.acai.da.fiona.exception.ProdutoJaExistenteException;
import org.controle.estoque.acai.da.fiona.exception.ProdutoNaoEncontradoException;

public class EstoqueService {

	private Map<Integer, Produto> produtos = new HashMap<>();

	public void cadastrarProduto(int id, String nome, int quantidade, UnidadeMedida unidadeMedida) {

		if (produtos.containsKey(id)) {
			throw new ProdutoJaExistenteException(id);
		}

		produtos.put(id, new Produto(id, nome, quantidade, unidadeMedida));
	}

	public void adicionarEstoque(int id, int quantidadeAlterada) {
		Produto produto = produtos.get(id);

		if (produto != null) {
			produto.setQuantidade(produto.getQuantidade() + quantidadeAlterada);
		} else {
			throw new ProdutoNaoEncontradoException(id);
		}
	}

	public void removerEstoque(int id, int quantidadeAlterada) {
		Produto produto = produtos.get(id);

		if (produto != null) {
			if (produto.getQuantidade() < quantidadeAlterada) {
				throw new EstoqueInsuficienteException(id);
			} else {
				produto.setQuantidade(produto.getQuantidade() - quantidadeAlterada);
			}
		} else {
			throw new ProdutoNaoEncontradoException(id);
		}
	}

	public Produto consultarEstoque(int id) {
		Produto produto = produtos.get(id);

		if (produto == null) {
			throw new ProdutoNaoEncontradoException(id);
		}

		return produto;
	}

	public Collection<Produto> listarEstoque() {
		return produtos.values();
	}


}
