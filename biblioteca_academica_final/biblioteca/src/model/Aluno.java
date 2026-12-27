package model;

/**
 * Representa um aluno da biblioteca.
 * 
 * Herda todos os atributos e métodos de Usuario.
 * Apenas sobrescreve o método getTipo() para retornar "Aluno".
 */
public class Aluno extends Usuario {

    /**
     * Cria um novo aluno com os dados informados.
     * Chama o construtor da classe pai (Usuario) usando super().
     */
    public Aluno(String nome, String matricula, String cpf, String email) {
        super(nome, matricula, cpf, email);
    }

    /**
     * Identifica este usuário como "Aluno".
     * Polimorfismo: cada subclasse retorna seu próprio tipo.
     */
    @Override
    public String getTipo() {
        return "Aluno";
    }
}
