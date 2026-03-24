package model;

/**
 * Classe abstrata base para representar uma pessoa no sistema.
 *
 * Demonstra o uso de heranca (um dos pilares da POO):
 * tanto Cliente quanto Tecnico herdam de Pessoa,
 * compartilhando atributos comuns como nome, telefone e email.
 *
 * @author Rodrigo
 */
public abstract class Pessoa {

    // Atributos protegidos para permitir acesso nas subclasses
    protected String nome;
    protected String telefone;
    protected String email;

    /**
     * Construtor da classe Pessoa.
     *
     * @param nome     nome completo da pessoa
     * @param telefone telefone de contato
     * @param email    email de contato
     */
    public Pessoa(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // --- Getters e Setters (Encapsulamento) ---

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Metodo abstrato que obriga as subclasses a implementarem
     * sua propria forma de exibicao (polimorfismo).
     *
     * @return string formatada com os dados da pessoa
     */
    public abstract String exibirResumo();

    @Override
    public String toString() {
        return nome + " | Tel: " + telefone + " | Email: " + email;
    }
}
