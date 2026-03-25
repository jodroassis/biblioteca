package sptech.school.service;

import sptech.school.exception.LivroException;
import sptech.school.model.Livro;
import sptech.school.model.StatusLivro;

import java.io.*;
import java.util.*;

public class Biblioteca {
    private HashMap<String, Livro> acervo = new HashMap<>();
    private HashMap<String, Integer> contagemEmprestimos = new HashMap<>();

    public void cadastrar(Livro livro) {
        if (acervo.containsKey(livro.getIsbn() )) {
            throw new LivroException("ISBN " + livro.getIsbn() + " já cadastrado");
        } else {
            acervo.put(livro.getIsbn(), livro);
        }
    }

    public void listarTodos() {
        for (Livro item : acervo.values()){
            System.out.println(item);
        }
    }

    public void relatorio() {
        int totalLivros = acervo.size();
        int totalEmprestado = 0;
        int totalDisponivel = 0;
        for (Livro item : acervo.values()){
            if (item.getStatus().equals(StatusLivro.DISPONIVEL)) {
                totalDisponivel++;
            }else if (item.getStatus().equals(StatusLivro.EMPRESTADO)) {
                totalEmprestado++;
            }
        }
        System.out.printf("Total de livros: %d%n", totalLivros);
        System.out.printf("Total de livros Disponíveis: %d%n", totalDisponivel);
        System.out.printf("Total de livros Emprestados: %d%n", totalEmprestado);
    }

    public Livro buscarPorIsbn(String isbn) {
        Livro livro = acervo.get(isbn);

        if (livro == null) {
            throw new LivroException("Livro com ISBN " + isbn + " não encontrado");
        }

        return livro;

    }

    public List<Livro> buscarPorTitulo(String titulo) {
        List<Livro> lista = new ArrayList<>();
        for (Livro item : acervo.values()) {
            if (item.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                lista.add(item);
            }
        }
        return lista;
    }

    public List<Livro> buscarPorAutor(String autor) {
        List<Livro> lista = new ArrayList<>();
        for (Livro item : acervo.values()) {
            if (item.getAutor().toLowerCase().contains(autor.toLowerCase())){
                lista.add(item);
            }
        }
        return lista;
    }

    public List<Livro> listarDisponiveis() {
        List<Livro> lista = new ArrayList<>();
        for (Livro item : acervo.values()) {
            if (item.getStatus().equals(StatusLivro.DISPONIVEL)) {
                lista.add(item);
            }
        }
        return lista;
    }

    public void emprestar(String isbn) {
        Livro livro = buscarPorIsbn(isbn);

        if (livro.getStatus().equals(StatusLivro.EMPRESTADO)){
            throw new LivroException("Livro já foi emprestado");
        }

        livro.setStatus(StatusLivro.EMPRESTADO);
        guardarISBN(isbn);
    }

    public void devolver(String isbn){
        Livro livro = buscarPorIsbn(isbn);

        if (livro.getStatus().equals(StatusLivro.DISPONIVEL)){
            throw new LivroException("Livro está disponível");
        }

        livro.setStatus(StatusLivro.DISPONIVEL);
    }

    public void remover(String isbn) {
        Livro livro = buscarPorIsbn(isbn);

        if (livro.getStatus().equals(StatusLivro.DISPONIVEL)) {
            acervo.remove(isbn);
        } else {
            throw new LivroException("Livro está com status de Emprestado");
        }
    }

    public void guardarISBN(String isbn) {
        contagemEmprestimos.put(isbn, contagemEmprestimos.getOrDefault(isbn, 0) + 1);
    }

    public Livro maisEmprestado() {
        if (contagemEmprestimos.isEmpty()) {
            throw new LivroException("Nenhum livro foi emprestado ainda");
        }

        String isbnMaisEmprestado = null;
        int maiorContagemAtual = 0;

        for (Map.Entry<String, Integer> entrada : contagemEmprestimos.entrySet()) {
            if (entrada.getValue() > maiorContagemAtual) {
                maiorContagemAtual = entrada.getValue();
                isbnMaisEmprestado = entrada.getKey();
            }
        }

        return buscarPorIsbn(isbnMaisEmprestado);
    }

    public void salvarAcervo() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("acervo.txt"));
            for (Livro livro : acervo.values()) {
                writer.write(
                            livro.getIsbn() + ";" +
                                livro.getTitulo() + ";" +
                                livro.getAutor() + ";" +
                                livro.getAno() + ";" +
                                livro.getStatus()
                );
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void carregarAcervo() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("acervo.txt"));
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");

                String isbn = partes[0];
                String titulo = partes[1];
                String autor = partes[2];
                int ano = Integer.parseInt(partes[3]);
                StatusLivro status = StatusLivro.valueOf(partes[4]);

                Livro livro = new Livro(isbn, titulo, autor, ano);
                livro.setStatus(status);
                acervo.put(isbn, livro);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Nenhum acervo salvo encontrado. Iniciando vazio.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
