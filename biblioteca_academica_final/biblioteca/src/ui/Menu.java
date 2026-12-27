package ui;

import model.Aluno;
import model.Professor;
import model.Usuario;
import model.Livro;
import service.BibliotecaService;
import java.util.Scanner;

/**
 * Interface de texto (console) do Sistema de Biblioteca Academica.
 * 
 * Esta classe contém o metodo main() - ponto de entrada do programa.
 * Ela exibe menus, lê as entradas do usuário e chama os métodos
 * da camada de serviço (BibliotecaService) para executar as ações.
 * 
 * Separação de responsabilidades:
 *   - Menu.java    -> lida com a interface (tela, entradas)
 *   - BibliotecaService.java -> lida com a lógica
 */
public class Menu {

    // Objeto de serviço: responsável por todas as operações
    private static BibliotecaService servico = new BibliotecaService();

    // Scanner: lê o que o usuário digita no console
    private static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        exibirCabecalho();

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    cadastrarUsuario();
                    break;
                case 3:
                    servico.listarLivros();
                    break;
                case 4:
                    servico.listarUsuarios();
                    break;
                case 5:
                    realizarEmprestimo();
                    break;
                case 6:
                    realizarDevolucao();
                    break;
                case 7:
                    servico.listarEmprestimos();
                    break;
                case 8:
                    consultarDisponibilidade();
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close(); // fecha o scanner ao sair
    }


    // ════════════════════════════════════════════════════════════
    //  EXIBIÇÃO DO MENU
    // ════════════════════════════════════════════════════════════


    private static void exibirCabecalho() {
        System.out.println("============================================");
        System.out.println("   SISTEMA DE BIBLIOTECA ACADEMICA          ");
        System.out.println("   Universidade - Gestao de Acervo          ");
        System.out.println("============================================");
    }

    /** Exibe as opções do menu principal. */
    private static void exibirMenu() {
        System.out.println("\n--------------------------------------------");
        System.out.println("  MENU PRINCIPAL");
        System.out.println("--------------------------------------------");
        System.out.println("  1. Cadastrar livro");
        System.out.println("  2. Cadastrar usuario (aluno ou professor)");
        System.out.println("  3. Listar todos os livros");
        System.out.println("  4. Listar todos os usuarios");
        System.out.println("  5. Realizar emprestimo");
        System.out.println("  6. Registrar devolucao");
        System.out.println("  7. Listar todos os emprestimos");
        System.out.println("  8. Consultar disponibilidade de livro");
        System.out.println("  0. Sair");
        System.out.println("--------------------------------------------");
    }


    // ════════════════════════════════════════════════════════════
    //  AÇÕES DO MENU
    // ════════════════════════════════════════════════════════════

    /** Solicita os dados de um livro e o cadastra no acervo. */
    private static void cadastrarLivro() {
        System.out.println("\n--- Cadastro de Livro ---");
        String titulo  = lerTexto("Titulo: ");
        String autor   = lerTexto("Autor: ");
        String isbn    = lerTexto("ISBN: ");
        int    ano     = lerInteiro("Ano de publicacao: ");
        String editora = lerTexto("Editora: ");

        Livro novoLivro = new Livro(titulo, autor, isbn, ano, editora);
        servico.cadastrarLivro(novoLivro);
    }

    /** Solicita os dados de um usuário e o cadastra na biblioteca. */
    private static void cadastrarUsuario() {
        System.out.println("\n--- Cadastro de Usuario ---");
        String nome      = lerTexto("Nome completo: ");
        String matricula = lerTexto("Matricula: ");
        String cpf       = lerTexto("CPF: ");
        String email     = lerTexto("Email: ");

        // Loop para garantir que o tipo seja válido
        String tipo = "";
        while (!tipo.equals("aluno") && !tipo.equals("professor")) {
            tipo = lerTexto("Tipo (aluno / professor): ").toLowerCase().trim();
            if (!tipo.equals("aluno") && !tipo.equals("professor")) {
                System.out.println("AVISO: Digite exatamente 'aluno' ou 'professor'.");
            }
        }

        // Polimorfismo: cria o objeto correto dependendo do tipo
        Usuario novoUsuario;
        if (tipo.equals("professor")) {
            novoUsuario = new Professor(nome, matricula, cpf, email);
        } else {
            novoUsuario = new Aluno(nome, matricula, cpf, email);
        }

        servico.cadastrarUsuario(novoUsuario);
    }

    /** Solicita matrícula e ISBN para realizar um empréstimo. */
    private static void realizarEmprestimo() {
        System.out.println("\n--- Realizar Emprestimo ---");
        String matricula = lerTexto("Matricula do usuario: ");
        String isbn      = lerTexto("ISBN do livro: ");
        servico.realizarEmprestimo(matricula, isbn);
    }

    /** Solicita o número do empréstimo para registrar a devolução. */
    private static void realizarDevolucao() {
        System.out.println("\n--- Registrar Devolucao ---");
        int numero = lerInteiro("Numero do emprestimo: ");
        servico.realizarDevolucao(numero);
    }

    /** Solicita o ISBN e exibe a disponibilidade do livro. */
    private static void consultarDisponibilidade() {
        System.out.println("\n--- Consultar Disponibilidade ---");
        String isbn = lerTexto("ISBN do livro: ");
        servico.consultarDisponibilidade(isbn);
    }


    // ════════════════════════════════════════════════════════════
    //  MÉTODOS AUXILIARES DE LEITURA
    // ════════════════════════════════════════════════════════════

    /**
     * Lê uma linha de texto digitada pelo usuário.
     * Repete o pedido se o campo ficar vazio.
     */
    private static String lerTexto(String mensagem) {
        String valor = "";
        while (valor.isEmpty()) {
            System.out.print(mensagem);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("AVISO: Este campo nao pode ser vazio.");
            }
        }
        return valor;
    }

    /**
     * Lê um número inteiro digitado pelo usuário.
     * Retorna 0 e exibe aviso se o valor não for um número válido.
     */
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("AVISO: Valor invalido. Usando 0.");
            return 0;
        }
    }
}
