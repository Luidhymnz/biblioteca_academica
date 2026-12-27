package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um empréstimo feito por um usuário.
 * 
 * Cada empréstimo tem um número único gerado automaticamente,
 * o usuário que pegou o(s) livro(s), a data e o status.
 * 
 * Status possíveis: "Ativo" ou "Devolvido".
 */
public class Emprestimo {

    // Contador estático: gera número único para cada empréstimo
    // (static significa que é compartilhado por todos os objetos Emprestimo)
    private static int proximoNumero = 1;

    // Atributos privados (encapsulamento)
    private int          numero;
    private Usuario      usuario;
    private List<Livro>  livros;       // ArrayList pode ter vários livros
    private LocalDate    dataEmprestimo;
    private LocalDate    dataDevolucao;
    private String       status;

    /**
     * Cria um novo empréstimo para o usuário informado.
     * O número é gerado automaticamente e a data é a data atual.
     */
    public Emprestimo(Usuario usuario) {
        this.numero         = proximoNumero++; // incrementa para o próximo
        this.usuario        = usuario;
        this.livros         = new ArrayList<>();
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao  = null;            // ainda não devolvido
        this.status         = "Ativo";
    }

    /**
     * Adiciona um livro a este empréstimo.
     */
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    /**
     * Registra a devolução: muda o status e libera todos os livros.
     */
    public void devolver() {
        this.status        = "Devolvido";
        this.dataDevolucao = LocalDate.now();

        // Marca cada livro como disponível novamente
        for (Livro livro : livros) {
            livro.setDisponivel(true);
        }
    }

    // ─── Getters ────────────────────────────────────────────────

    public int           getNumero()         { return numero; }
    public Usuario       getUsuario()        { return usuario; }
    public List<Livro>   getLivros()         { return livros; }
    public String        getStatus()         { return status; }
    public LocalDate     getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate     getDataDevolucao()  { return dataDevolucao; }

    /**
     * Exibe as informações do empréstimo em formato de texto.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Emprestimo #").append(numero)
          .append(" | Usuario: ").append(usuario.getNome())
          .append(" | Data: ").append(dataEmprestimo)
          .append(" | Status: ").append(status);

        sb.append("\n  Livros:");
        for (Livro livro : livros) {
            sb.append("\n    - ").append(livro.getTitulo())
              .append(" (ISBN: ").append(livro.getIsbn()).append(")");
        }

        if (dataDevolucao != null) {
            sb.append("\n  Data de devolucao: ").append(dataDevolucao);
        }

        return sb.toString();
    }
}
