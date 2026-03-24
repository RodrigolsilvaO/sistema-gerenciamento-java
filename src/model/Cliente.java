package model;

/**
 * Classe que representa um Cliente do sistema de telecomunicacoes.
 *
 * Herda de Pessoa (demonstrando heranca) e adiciona atributos
 * especificos como CPF e endereco de instalacao.
 *
 * @author Rodrigo
 */
public class Cliente extends Pessoa {

    private String cpf;
    private String endereco;

    /**
     * Construtor completo do Cliente.
     *
     * @param nome     nome completo do cliente
     * @param telefone telefone de contato
     * @param email    email de contato
     * @param cpf      CPF do cliente
     * @param endereco endereco de instalacao/atendimento
     */
    public Cliente(String nome, String telefone, String email, String cpf, String endereco) {
        super(nome, telefone, email); // Chama o construtor da superclasse
        this.cpf = cpf;
        this.endereco = endereco;
    }

    // --- Getters e Setters ---

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    /**
     * Implementacao do metodo abstrato de Pessoa (polimorfismo).
     * Exibe um resumo formatado dos dados do cliente.
     */
    @Override
    public String exibirResumo() {
        return String.format("Cliente: %s | CPF: %s | Endereco: %s", nome, cpf, endereco);
    }

    @Override
    public String toString() {
        return String.format("%s | CPF: %s | Endereco: %s", super.toString(), cpf, endereco);
    }
}
