package sptech.school.model;

public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private Integer ano;
    private StatusLivro status = StatusLivro.DISPONIVEL;

    public Livro(String isbn, String titulo, String autor, Integer ano) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public StatusLivro getStatus() {
        return status;
    }

    public void setStatus(StatusLivro status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "[" +
                "ISBN: " + isbn +
                "] " + titulo +
                " - " + autor +
                " (" + ano +
                ") | Status: " + status;
    }
}
