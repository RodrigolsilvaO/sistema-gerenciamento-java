package model;

/**
 * Classe que representa um Tecnico de campo.
 *
 * Herda de Pessoa e adiciona atributos especificos como
 * matricula e especialidade tecnica (ex: fibra optica, rede movel).
 *
 * @author Rodrigo
 */
public class Tecnico extends Pessoa {

    private String matricula;
    private String especialidade;

    /**
     * Construtor completo do Tecnico.
     *
     * @param nome          nome completo do tecnico
     * @param telefone      telefone de contato
     * @param email         email corporativo
     * @param matricula     matricula funcional
     * @param especialidade area de especialidade tecnica
     */
    public Tecnico(String nome, String telefone, String email, String matricula, String especialidade) {
        super(nome, telefone, email);
        this.matricula = matricula;
        this.especialidade = especialidade;
    }

    // --- Getters e Setters ---

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    /**
     * Implementacao do metodo abstrato de Pessoa (polimorfismo).
     * Exibe um resumo formatado dos dados do tecnico.
     */
    @Override
    public String exibirResumo() {
        return String.format("Tecnico: %s | Mat: %s | Esp: %s", nome, matricula, especialidade);
    }

    @Override
    public String toString() {
        return String.format("%s | Mat: %s | Especialidade: %s", super.toString(), matricula, especialidade);
    }
}
