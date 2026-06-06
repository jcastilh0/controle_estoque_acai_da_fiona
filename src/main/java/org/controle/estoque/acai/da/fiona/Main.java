package org.controle.estoque.acai.da.fiona;

import java.util.Map;
import java.util.Scanner;

import org.controle.estoque.acai.da.fiona.application.EstoqueService;
import org.controle.estoque.acai.da.fiona.domain.model.Produto;
import org.controle.estoque.acai.da.fiona.domain.model.UnidadeMedida;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		EstoqueService estoqueService = new EstoqueService();

		int opcao;

		do {
			System.out.println("\n=== SISTEMA DE CONTROLE DE ESTOQUE ===");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Adicionar estoque");
			System.out.println("3 - Remover estoque");
			System.out.println("4 - Consultar produto");
			System.out.println("5 - Exibir lista de produtoa cadastrados");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");

			opcao = scanner.nextInt();

			try {
				switch (opcao) {

				case 1:
					System.out.print("ID do produto: ");
					int id = scanner.nextInt();
					scanner.nextLine();

					System.out.print("Nome do produto: ");
					String nome = scanner.nextLine();

					System.out.print("Quantidade inicial: ");
					int quantidade = scanner.nextInt();

					System.out.println("\nUnidades disponíveis:");

					for (UnidadeMedida unidade : UnidadeMedida.values()) {
						System.out.println("- " + unidade);
					}

					System.out.print("Informe a unidade de medida: ");

					UnidadeMedida unidadeMedida = null;

					while (unidadeMedida == null) {
						try {

							System.out.println("\nUnidades disponíveis:");

							for (UnidadeMedida unidade : UnidadeMedida.values()) {
								System.out.println("- " + unidade);
							}

							System.out.print("Informe a unidade de medida: ");

							String unidadeInformada = scanner.next().toUpperCase();

							unidadeMedida = UnidadeMedida.valueOf(unidadeInformada);

						} catch (IllegalArgumentException e) {
							System.out.println("Unidade inválida! Escolha uma das opções exibidas.");
						}

					}

					estoqueService.cadastrarProduto(id, nome, quantidade, unidadeMedida);

					System.out.println("Produto cadastrado com sucesso!");
					break;

				case 2:
					System.out.print("ID do produto: ");
					id = scanner.nextInt();

					System.out.print("Quantidade a adicionar: ");
					quantidade = scanner.nextInt();

					estoqueService.adicionarEstoque(id, quantidade);

					System.out.println("Estoque atualizado com sucesso!");
					break;

				case 3:
					System.out.print("ID do produto: ");
					id = scanner.nextInt();

					System.out.print("Quantidade a remover: ");
					quantidade = scanner.nextInt();

					estoqueService.removerEstoque(id, quantidade);

					System.out.println("Estoque atualizado com sucesso!");
					break;

				case 4:
					System.out.print("ID do produto: ");
					id = scanner.nextInt();

					Produto produtoConsultado = estoqueService.consultarEstoque(id);

					System.out.println("\n=== DADOS DO PRODUTO ===");
					System.out.println("ID: " + produtoConsultado.getId());
					System.out.println("Nome: " + produtoConsultado.getNome());
					System.out.println("Quantidade: " + produtoConsultado.getQuantidade() + " "
							+ produtoConsultado.getUnidadeMedida());
					break;

				case 5:

					if (estoqueService.listarEstoque().isEmpty()) {
						System.out.println("Nenhum produto cadastrado.");
					} else {
						System.out.println("\n=== ESTOQUE ===");
						for (Produto produtos : estoqueService.listarEstoque()) {
							System.out.println("ID: " + produtos.getId() + " | Nome: " + produtos.getNome()
									+ " | Quantidade: " + produtos.getQuantidade() + " " + produtos.getUnidadeMedida());
						}
					}

					break;

				case 0:
					System.out.println("Encerrando sistema...");
					break;

				default:
					System.out.println("Opção inválida!");
				}

			} catch (RuntimeException e) {
				System.out.println("Erro: " + e.getMessage());
			}

		} while (opcao != 0);

		scanner.close();
	}
}