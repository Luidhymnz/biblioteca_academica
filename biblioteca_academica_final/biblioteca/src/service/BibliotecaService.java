package service;

import model.Aluno;
import model.Emprestimo;
import model.Livro;
import model.Professor;
import model.Usuario;

import java.util.ArrayList;
import java.util.List;

/**
 * Camada de serviço: contém toda a lógica de negócio da biblioteca.
 * 
 * Esta classe gerencia três listas:
 *   - acervo:      todos os livros cadastrados
 *   - usuarios:    todos os usuários cadastrados
 *   - emprestimos: todos os empréstimos realizados
 * 
 * A interface (Menu.java) chama os métodos desta classe para
 * realizar as operações. Isso mantém a lógica separada da tela.
 */
public class BibliotecaService {

    // Listas que armazenam os dados em memória (Collections)
    private List<Livro>      acervo      = new ArrayList<>();
    private List<Usuario>    usuarios    = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();


    // ════════════════════════════════════════════════════════════
    //  LIVROS
    // ════════════════════════════════════════════════════════════

    /**
     * Cadastra um livro no acervo.
     * Verifica se já existe um livro com o mesmo ISBN antes de cadastrar.
     */
    public void cadastrarLivro(Livro livro) {
        // Validação: ISBN duplicado
        if (buscarLivroPorIsbn(livro.getIsbn()) != null) {
            System.out.println("AVISO: Ja existe um livro com o ISBN " + livro.getIsbn() + ". Cadastro cancelado.");
            return;
        }
        acervo.add(livro);
        System.out.println("OK: Livro cadastrado com sucesso -> " + livro.getTitulo());
    }

    /**
     * Busca um livro pelo ISBN.
     * Retorna o livro encontrado ou null se não existir.
     */
    public Livro buscarLivroPorIsbn(String isbn) {
        for (Livro livro : acervo) {
            if (livro.getIsbn().equalsIgnoreCase(isbn)) {
                return livro;
            }
        }
        return null; // não encontrado
    }

    /**
     * Exibe todos os livros do acervo com seu status de disponibilidade.
     */
    public void listarLivros() {
        if (acervo.isEmpty()) {
            System.out.println("Nenhum livro cadastrado ainda.");
            return;
        }
        System.out.println("\n=== ACERVO DE LIVROS ===");
        for (Livro livro : acervo) {
            System.out.println("  " + livro);
        }
        System.out.println("Total: " + acervo.size() + " livro(s).");
    }


    // ════════════════════════════════════════════════════════════
    //  USUARIOS
    // ════════════════════════════════════════════════════════════

    /**
     * Cadastra um usuário (Aluno ou Professor) na biblioteca.
     * Verifica se já existe um usuário com a mesma matrícula.
     */
    public void cadastrarUsuario(Usuario usuario) {
        // Validação: matrícula duplicada
        if (buscarUsuarioPorMatricula(usuario.getMatricula()) != null) {
            System.out.println("AVISO: Ja existe um usuario com a matricula " + usuario.getMatricula() + ". Cadastro cancelado.");
            return;
        }
        usuarios.add(usuario);
        System.out.println("OK: Usuario cadastrado com sucesso -> " + usuario.getNome() + " [" + usuario.getTipo() + "]");
    }

    /**
     * Busca um usuário pela matrícula.
     * Retorna o usuário encontrado ou null se não existir.
     */
    public Usuario buscarUsuarioPorMatricula(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return usuario;
            }
        }
        return null; // não encontrado
    }

    /**
     * Exibe todos os usuários cadastrados.
     */
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado ainda.");
            return;
        }
        System.out.println("\n=== USUARIOS CADASTRADOS ===");
        for (Usuario usuario : usuarios) {
            System.out.println("  " + usuario);
        }
        System.out.println("Total: " + usuarios.size() + " usuario(s).");
    }


    // ════════════════════════════════════════════════════════════
    //  EMPRESTIMOS
    // ════════════════════════════════════════════════════════════

    /**
     * Realiza um empréstimo: associa um livro a um usuário.
     * 
     * Validações realizadas:
     *   1. O usuário deve existir (pela matrícula)
     *   2. O livro deve existir (pelo ISBN)
     *   3. O livro deve estar disponível
     * 
     * @return o empréstimo criado, ou null se houve algum erro
     */
    public Emprestimo realizarEmprestimo(String matricula, String isbn) {
        // 1. Verifica se o usuário existe
        Usuario usuario = buscarUsuarioPorMatricula(matricula);
        if (usuario == null) {
            System.out.println("ERRO: Usuario com matricula '" + matricula + "' nao encontrado.");
            return null;
        }

        // 2. Verifica se o livro existe
        Livro livro = buscarLivroPorIsbn(isbn);
        if (livro == null) {
            System.out.println("ERRO: Livro com ISBN '" + isbn + "' nao encontrado.");
            return null;
        }

        // 3. Verifica se o livro está disponível
        if (!livro.isDisponivel()) {
            System.out.println("ERRO: O livro '" + livro.getTitulo() + "' esta emprestado no momento.");
            return null;
        }

        // Tudo certo: cria o empréstimo
        Emprestimo emprestimo = new Emprestimo(usuario);
        emprestimo.adicionarLivro(livro);
        livro.setDisponivel(false); // marca o livro como indisponível

        emprestimos.add(emprestimo);

        System.out.println("OK: Emprestimo realizado com sucesso!");
        System.out.println("  " + emprestimo);
        return emprestimo;
    }

    /**
     * Registra a devolução de um empréstimo pelo número.
     * Libera automaticamente os livros do empréstimo.
     */
    public void realizarDevolucao(int numeroEmprestimo) {
        // Procura o empréstimo pelo número
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getNumero() == numeroEmprestimo) {

                // Verifica se já foi devolvido
                if (emprestimo.getStatus().equals("Devolvido")) {
                    System.out.println("AVISO: Este emprestimo (#" + numeroEmprestimo + ") ja foi devolvido.");
                    return;
                }

                // Registra a devolução
                emprestimo.devolver();
                System.out.println("OK: Devolucao registrada com sucesso!");
                System.out.println("  " + emprestimo);
                return;
            }
        }
        // Se chegou aqui, o número não foi encontrado
        System.out.println("ERRO: Emprestimo #" + numeroEmprestimo + " nao encontrado.");
    }

    /**
     * Exibe todos os empréstimos registrados (ativos e devolvidos).
     */
    public void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado ainda.");
            return;
        }
        System.out.println("\n=== EMPRESTIMOS ===");
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("  " + emprestimo);
            System.out.println();
        }
        System.out.println("Total: " + emprestimos.size() + " emprestimo(s).");
    }

    /**
     * Consulta e exibe a disponibilidade de um livro pelo ISBN.
     */
    public void consultarDisponibilidade(String isbn) {
        Livro livro = buscarLivroPorIsbn(isbn);
        if (livro == null) {
            System.out.println("ERRO: Livro com ISBN '" + isbn + "' nao encontrado.");
            return;
        }
        if (livro.isDisponivel()) {
            System.out.println("OK: O livro '" + livro.getTitulo() + "' esta DISPONIVEL.");
        } else {
            System.out.println("INFO: O livro '" + livro.getTitulo() + "' esta EMPRESTADO no momento.");
        }
    }
}
