package model;

/**
 * Representa um professor da biblioteca.
 * 
 * Herda todos os atributos e métodos de Usuario.
 * Apenas sobrescreve o método getTipo() para retornar "Professor".
 */
public class Professor extends Usuario {

    /**
     * Cria um novo professor com os dados informados.
     * Chama o construtor da classe pai (Usuario) usando super().
     */
    public Professor(String nome, String matricula, String cpf, String email) {
        super(nome, matricula, cpf, email);
    }

    /**
     * Identifica este usuário como "Professor".
     * Polimorfismo: cada subclasse retorna seu próprio tipo.
     */
    @Override
    public String getTipo() {
        return "Professor";
    }
}
