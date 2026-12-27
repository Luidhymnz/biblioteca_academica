package model;

/**
 * Classe abstrata que representa um usuário da biblioteca.
 * 
 * As classes Aluno e Professor herdam desta classe.
 * Isso é chamado de HERANÇA - um conceito fundamental da POO.
 * 
 * Encapsulamento: todos os atributos são privados (-).
 * O acesso é feito somente por métodos públicos (getters/setters).
 */
public abstract class Usuario {

    // Atributos privados (encapsulamento)
    private String nome;
    private String matricula;
    private String cpf;
    private String email;

    /**
     * Construtor: inicializa os dados do usuário.
     */
    public Usuario(String nome, String matricula, String cpf, String email) {
        this.nome      = nome;
        this.matricula = matricula;
        this.cpf       = cpf;
        this.email     = email;
    }

    // ─── Getters (leitura dos atributos privados) ───────────────

    public String getNome()      { return nome; }
    public String getMatricula() { return matricula; }
    public String getCpf()       { return cpf; }
    public String getEmail()     { return email; }

    // ─── Setters (alteração dos atributos privados) ─────────────

    public void setNome(String nome)   { this.nome  = nome; }
    public void setEmail(String email) { this.email = email; }

    /**
     * Método abstrato: cada subclasse DEVE implementar seu próprio tipo.
     * Isso é POLIMORFISMO - comportamento diferente para cada tipo de usuário.
     */
    public abstract String getTipo();

    /**
     * Retorna uma representação em texto do usuário.
     * Usa getTipo() que será "Aluno" ou "Professor" dependendo do objeto.
     */
    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nome
             + " | Matricula: " + matricula
             + " | CPF: "       + cpf
             + " | Email: "     + email;
    }
}
