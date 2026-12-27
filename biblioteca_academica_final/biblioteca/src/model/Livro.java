package model;

/**
 * Representa um livro do acervo da biblioteca.
 * 
 * Contém informações como título, autor, ISBN, ano, editora
 * e se o livro está disponível para empréstimo.
 */
public class Livro {

    // Atributos privados (encapsulamento)
    private String  titulo;
    private String  autor;
    private String  isbn;
    private int     ano;
    private String  editora;
    private boolean disponivel; // true = disponível, false = emprestado

    /**
     * Cria um novo livro. Todo livro começa disponível.
     */
    public Livro(String titulo, String autor, String isbn, int ano, String editora) {
        this.titulo    = titulo;
        this.autor     = autor;
        this.isbn      = isbn;
        this.ano       = ano;
        this.editora   = editora;
        this.disponivel = true; // começa disponível por padrão
    }

    // ─── Getters ────────────────────────────────────────────────

    public String  getTitulo()    { return titulo; }
    public String  getAutor()     { return autor; }
    public String  getIsbn()      { return isbn; }
    public int     getAno()       { return ano; }
    public String  getEditora()   { return editora; }
    public boolean isDisponivel() { return disponivel; }

    // ─── Setter (apenas disponibilidade pode ser alterada) ──────

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Exibe as informações do livro em formato de texto.
     */
    @Override
    public String toString() {
        String status = disponivel ? "Disponivel" : "Emprestado";
        return "ISBN: " + isbn
             + " | " + titulo
             + " - " + autor
             + " | " + editora
             + " (" + ano + ")"
             + " | " + status;
    }
}
