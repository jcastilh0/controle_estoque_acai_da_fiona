package org.controle.estoque.acai.da.fiona.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.controle.estoque.acai.da.fiona.application.EstoqueService;
import org.controle.estoque.acai.da.fiona.domain.model.Produto;
import org.controle.estoque.acai.da.fiona.domain.model.UnidadeMedida;
import org.controle.estoque.acai.da.fiona.exception.EstoqueInsuficienteException;
import org.controle.estoque.acai.da.fiona.exception.ProdutoJaExistenteException;
import org.controle.estoque.acai.da.fiona.exception.ProdutoNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EstoqueServiceTest {

	private EstoqueService estoqueService;

	@BeforeEach
	void setUp() {
		estoqueService = new EstoqueService();
		estoqueService.cadastrarProduto(1, "Açaí Premium", 10, UnidadeMedida.KG);
	}

	@Test
	void deveCadastrarProduto() {
		Produto produto = estoqueService.consultarEstoque(1);

		assertEquals(10, produto.getQuantidade());
	}

	@Test
	void deveAdicionarEstoque() {
		estoqueService.adicionarEstoque(1, 5);

		Produto produto = estoqueService.consultarEstoque(1);

		assertEquals(15, produto.getQuantidade());
	}

	@Test
	public void deveRemoverEstoque() {
		estoqueService.removerEstoque(1, 3);

		Produto produto = estoqueService.consultarEstoque(1);

		assertEquals(7, produto.getQuantidade());
	}

	@Test
	void deveCadastrarProdutoComUnidadeMedida() {

		estoqueService.cadastrarProduto(1, "Açaí", 50, UnidadeMedida.KG);

		Produto produto = estoqueService.consultarEstoque(1);

		assertEquals(UnidadeMedida.KG, produto.getUnidadeMedida());
	}

	@Test
	void naoDeveCadastrarProdutoComIdJaExistente() {

		assertThrows(ProdutoJaExistenteException.class,
					 () -> estoqueService.cadastrarProduto(1, "Açaí Tradicional", 10, UnidadeMedida.KG));
	}

	@Test
	void naoDeveAdicionarEstoqueParaProdutoInexistente() {

		assertThrows(ProdutoNaoEncontradoException.class, () -> estoqueService.adicionarEstoque(99, 5));
	}

	@Test
	void naoDeveRemoverEstoqueDeProdutoInexistente() {

		assertThrows(ProdutoNaoEncontradoException.class, () -> estoqueService.removerEstoque(99, 5));
	}

	@Test
	void naoDeveRemoverQuantidadeMaiorQueEstoqueDisponivel() {

		assertThrows(EstoqueInsuficienteException.class, () -> estoqueService.removerEstoque(1, 20));
	}

	@Test
	void naoDeveConsultarProdutoInexistente() {

		assertThrows(ProdutoNaoEncontradoException.class, () -> estoqueService.consultarEstoque(99));
	}

	@Test
	void naoDeveAlterarEstoqueQuandoQuantidadeForMaiorQueDisponivel() {

		assertThrows(EstoqueInsuficienteException.class, () -> estoqueService.removerEstoque(1, 20));

		Produto produto = estoqueService.consultarEstoque(1);

		assertEquals(10, produto.getQuantidade());
	}
}