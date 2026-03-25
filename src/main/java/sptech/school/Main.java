package sptech.school;

import sptech.school.exception.LivroException;
import sptech.school.model.Livro;
import sptech.school.service.Biblioteca;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static String digitarIsbn() {
        System.out.print("ISBN: ");
        return scanner.nextLine();
    }

    static String digitarTitulo() {
        System.out.print("Título: ");
        return scanner.nextLine();
    }

    static String digitarAutor() {
        System.out.print("Autor: ");
        return scanner.nextLine();
    }

    static Integer digitarAno() {
        System.out.print("Ano: ");
        Integer ano = scanner.nextInt();
        scanner.nextLine();
        return ano;
    }

    static void main() {

        // ETAPA 5
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.carregarAcervo();

        while(true) {
            System.out.println("""
                    === BIBLIOTECA ===
                    1. Cadastrar livro
                    2. Buscar por ISBN
                    3. Buscar por título
                    4. Buscar por autor
                    5. Listar todos
                    6. Listar disponíveis
                    7. Emprestar
                    8. Devolver
                    9. Relatório
                    0. Sair
                    Escolha uma opção:
                    """);
            int opcao = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcao) {
                    case 1 -> {
                        String isbn = digitarIsbn();
                        String titulo = digitarTitulo();
                        String autor = digitarAutor();
                        Integer ano = digitarAno();

                        Livro livro = new Livro(isbn, titulo, autor, ano);
                        biblioteca.cadastrar(livro);
                    }
                    case 2 -> {
                        String isbnBuscar = digitarIsbn();

                        Livro encontrado = biblioteca.buscarPorIsbn(isbnBuscar);
                        System.out.println(encontrado);
                    }
                    case 3 -> {
                        String tituloBuscar = digitarTitulo();

                        List<Livro> resultado = biblioteca.buscarPorTitulo(tituloBuscar);
                        for (Livro item : resultado) {
                            System.out.println(item);
                        }
                    }
                    case 4 -> {
                        String autorBuscar = digitarAutor();

                        List<Livro> encontradoPorAutor = biblioteca.buscarPorAutor(autorBuscar);
                        for (Livro l : encontradoPorAutor) {
                            System.out.println(l);
                        }

                    }
                    case 5 ->
                         biblioteca.listarTodos();
                    case 6 -> {
                        List<Livro> resultado = biblioteca.listarDisponiveis();
                        for (Livro l : resultado) {
                            System.out.println(l);
                        }
                    }
                    case 7 -> {
                        String isbnEmprestar = digitarIsbn();

                        biblioteca.emprestar(isbnEmprestar);
                    }
                    case 8 -> {
                        String isbnDevolver = digitarIsbn();

                        biblioteca.devolver(isbnDevolver);
                    }
                    case 9 ->
                        biblioteca.relatorio();
                    case 0 -> {
                        biblioteca.salvarAcervo();
                        System.out.println("Saindo...");
                        return;
                    }
                    default ->
                        System.out.println("Opção inválida, por favor, selecionar outra opção.");
                }
            } catch (LivroException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

    }
}
