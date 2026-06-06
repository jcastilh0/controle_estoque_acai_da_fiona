package org.controle.estoque.acai.da.fiona.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProdutoTest {

	@Test
	void deveCriarProdutoCorretamente() {

		Produto produto = new Produto(1, "Açaí Tradicional", 50, UnidadeMedida.KG);

		assertEquals(1, produto.getId());
		assertEquals("Açaí Tradicional", produto.getNome());
		assertEquals(50, produto.getQuantidade());
		assertEquals(UnidadeMedida.KG, produto.getUnidadeMedida());
	}

	@Test
	void deveAlterarQuantidadeDoProduto() {

		Produto produto = new Produto(1, "Açaí Tradicional", 50, UnidadeMedida.KG);

		produto.setQuantidade(80);

		assertEquals(80, produto.getQuantidade());
	}

	@Test
	void deveRetornarIdCorreto() {

		Produto produto = new Produto(10, "Leite Condensado", 20, UnidadeMedida.LITRO);

		assertEquals(10, produto.getId());
	}

	@Test
	void deveRetornarNomeCorreto() {

		Produto produto = new Produto(2, "Granola", 15, UnidadeMedida.KG);

		assertEquals("Granola", produto.getNome());
	}

	@Test
	void deveRetornarUnidadeMedidaCorreta() {

		Produto produto = new Produto(3, "Copo", 100, UnidadeMedida.UNIDADE);

		assertEquals(UnidadeMedida.UNIDADE, produto.getUnidadeMedida());
	}
}