package br.farmacia.sistema;

import java.util.ArrayList;
import java.util.Scanner;

public class Service {
    public void adicionarProduto(ArrayList<Estoque> estoqueList) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        System.out.println("Digite a quantidade do produto: ");
        double quantidade = scanner.nextDouble();
        System.out.println("Digite o preço do produto: ");
        double preco = scanner.nextDouble();

        Estoque novoProduto = new Estoque(nome, estoqueList.size() + 1, quantidade, preco);
        estoqueList.add(novoProduto);
        System.out.println("Produto adicionado com sucesso!");
    }

    public void removerProduto(ArrayList<Estoque> estoqueList, int id) {
        // Remover o produto da lista de estoque com base no ID
        for (int i = 0; i < estoqueList.size(); i++) {
            Estoque produto = estoqueList.get(i);
            if (produto.getId() == id) {
                estoqueList.remove(i);
                System.out.println("Produto removido com sucesso.");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    public void listarProdutos(ArrayList<Estoque> estoqueList) {
        if (estoqueList.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        System.out.println("=== Lista de Produtos ===");
        for (Estoque produto : estoqueList) {
            System.out.println("ID: " + produto.getId());
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Quantidade: " + produto.getQuantidade());
            System.out.println("Preço: " + produto.getPreco());
            System.out.println("-------------------------");
        }
    }
}
