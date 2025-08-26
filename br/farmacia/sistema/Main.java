package br.farmacia.sistema;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Service service = new Service();
        ArrayList<Estoque> estoqueList = new ArrayList<>();

        boolean parar = false;
        int id = 1;



    do {
        exibirMenu();
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                // Adicionar Produto
                service.adicionarProduto(estoqueList);
                break;
            case 2:
                // Remover Produto
                service.removerProduto(estoqueList, id);
                break;
            case 3:
                // Listar Produtos
                service.listarProdutos(estoqueList);
                break;
            case 4:
                parar = true;
                System.out.println("Saindo do sistema...");
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    } while (!parar);
}

    public static void exibirMenu() {
        System.out.println("=== Sistema de Farmácia Estoque ===");
        System.out.println("1. Adicionar Produto");
        System.out.println("2. Remover Produto");
        System.out.println("3. Listar Produtos");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");
    }
}
