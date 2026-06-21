package trabalhoestruturadedados;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArvoreLivros arvore = new ArvoreLivros();

        // Livros iniciais
        arvore.inserir(new Livro("Java", "Ana", 2020));
        arvore.inserir(new Livro("Banco de Dados", "Carlos", 2019));
        arvore.inserir(new Livro("Algoritmos", "Pedro", 2018));
        arvore.inserir(new Livro("Estrutura de Dados", "Maria", 2021));
        arvore.inserir(new Livro("POO", "Lucas", 2022));
        arvore.inserir(new Livro("Redes", "Joao", 2017));
        arvore.inserir(new Livro("Sistemas Operacionais", "Paulo", 2016));
        arvore.inserir(new Livro("Web", "Julia", 2023));

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar livro");
            System.out.println("3 - Remover livro");
            System.out.println("4 - Exibir em ordem");
            System.out.println("5 - Exibir pré-ordem");
            System.out.println("6 - Exibir pós-ordem");
            System.out.println("0 - Sair");

            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {

                System.out.print("Título: ");
                String titulo = sc.nextLine();

                System.out.print("Autor: ");
                String autor = sc.nextLine();

                System.out.print("Ano: ");
                int ano = sc.nextInt();
                sc.nextLine();

                Livro livro = new Livro(titulo, autor, ano);
                arvore.inserir(livro);

                System.out.println("Livro inserido!");

            } else if (opcao == 2) {

                System.out.print("Título para busca: ");
                String titulo = sc.nextLine();

                Livro livro = arvore.buscar(titulo);

                if (livro != null) {
                    System.out.println(livro);
                } else {
                    System.out.println("Livro não encontrado.");
                }

            } else if (opcao == 3) {

                System.out.print("Título para remover: ");
                String titulo = sc.nextLine();

                arvore.remover(titulo);

                System.out.println("Livro removido!");

            } else if (opcao == 4) {

                System.out.println("\nLivros em ordem:");
                arvore.emOrdem();

            } else if (opcao == 5) {

                System.out.println("\nLivros em pré-ordem:");
                arvore.preOrdem();

            } else if (opcao == 6) {

                System.out.println("\nLivros em pós-ordem:");
                arvore.posOrdem();

            } else if (opcao == 0) {

                System.out.println("Programa encerrado.");

            } else {

                System.out.println("Opção inválida!");

            }
        }

        sc.close();
    }
}