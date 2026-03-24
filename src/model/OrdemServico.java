package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe principal que representa uma Ordem de Servico (OS).
 *
 * Uma OS registra um chamado de atendimento tecnico na area de
 * telecomunicacoes, contendo informacoes do cliente, do tecnico
 * responsavel, descricao do problema e status do atendimento.
 *
 * Demonstra: encapsulamento, composicao (possui Cliente e Tecnico),
 * uso de enums e formatacao de datas.
 *
 * @author Rodrigo
 */
public class OrdemServico {

    // Contador estatico para gerar IDs unicos automaticamente
    private static int contadorId = 0;

    // Formato padrao para exibicao de datas
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Atributos da Ordem de Servico
    private int id;
    private String descricao;
    private String observacoes;
    private StatusOrdem status;
    private Prioridade prioridade;
    private Cliente cliente;
    private Tecnico tecnico;
    private LocalDateTime dataAbertura;
    private LocalDateTime dataFechamento;

    /**
     * Construtor para criacao de uma nova Ordem de Servico.
     * O ID e gerado automaticamente e a data de abertura e definida
     * como o momento atual.
     *
     * @param descricao   descricao do servico/problema
     * @param prioridade  nivel de prioridade
     * @param cliente     cliente solicitante
     * @param tecnico     tecnico responsavel
     */
    public OrdemServico(String descricao, Prioridade prioridade, Cliente cliente, Tecnico tecnico) {
        this.id = ++contadorId;
        this.descricao = descricao;
        this.observacoes = "";
        this.status = StatusOrdem.ABERTA; // Toda OS nasce com status ABERTA
        this.prioridade = prioridade;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.dataAbertura = LocalDateTime.now();
        this.dataFechamento = null;
    }

    // --- Getters e Setters (Encapsulamento) ---

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public StatusOrdem getStatus() {
        return status;
    }

    /**
     * Altera o status da OS. Se o novo status for CONCLUIDA ou CANCELADA,
     * registra automaticamente a data de fechamento.
     *
     * @param status novo status da ordem
     */
    public void setStatus(StatusOrdem status) {
        this.status = status;
        // Registra a data de fechamento quando a OS e concluida ou cancelada
        if (status == StatusOrdem.CONCLUIDA || status == StatusOrdem.CANCELADA) {
            this.dataFechamento = LocalDateTime.now();
        }
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }

    /**
     * Retorna a data de abertura formatada para exibicao.
     */
    public String getDataAberturaFormatada() {
        return dataAbertura.format(FORMATO_DATA);
    }

    /**
     * Retorna a data de fechamento formatada, ou "---" se ainda nao fechou.
     */
    public String getDataFechamentoFormatada() {
        return dataFechamento != null ? dataFechamento.format(FORMATO_DATA) : "---";
    }

    /**
     * Verifica se a OS esta aberta (nao concluida nem cancelada).
     */
    public boolean isAberta() {
        return status == StatusOrdem.ABERTA || status == StatusOrdem.EM_ANDAMENTO;
    }

    /**
     * Exibe uma linha resumida da OS para listagens em tabela.
     */
    public String toResumo() {
        return String.format("| %-4d | %-30.30s | %-14s | %-12s | %-20.20s | %-20.20s |",
                id,
                descricao,
                status.getDescricao(),
                prioridade.getDescricao(),
                cliente.getNome(),
                tecnico.getNome());
    }

    /**
     * Exibe os detalhes completos da OS de forma formatada.
     */
    public String toDetalhes() {
        StringBuilder sb = new StringBuilder();
        String linha = "+--------------------------------------------------+";

        sb.append(linha).append("\n");
        sb.append(String.format("| ORDEM DE SERVICO #%-30d |%n", id));
        sb.append(linha).append("\n");
        sb.append(String.format("| Descricao  : %-35.35s|%n", descricao));
        sb.append(String.format("| Status     : %-35s|%n", status.getDescricao()));
        sb.append(String.format("| Prioridade : %-35s|%n", prioridade.getDescricao()));
        sb.append(String.format("| Cliente    : %-35.35s|%n", cliente.getNome()));
        sb.append(String.format("| Endereco   : %-35.35s|%n", cliente.getEndereco()));
        sb.append(String.format("| Tecnico    : %-35.35s|%n", tecnico.getNome()));
        sb.append(String.format("| Especialid.: %-35.35s|%n", tecnico.getEspecialidade()));
        sb.append(String.format("| Abertura   : %-35s|%n", getDataAberturaFormatada()));
        sb.append(String.format("| Fechamento : %-35s|%n", getDataFechamentoFormatada()));
        sb.append(String.format("| Observacoes: %-35.35s|%n",
                observacoes.isEmpty() ? "Nenhuma" : observacoes));
        sb.append(linha);

        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("OS #%d - %s [%s] (%s)", id, descricao, status, prioridade);
    }

    /**
     * Permite redefinir o contador de IDs (usado ao carregar dados de exemplo).
     *
     * @param valor novo valor inicial do contador
     */
    public static void resetContador(int valor) {
        contadorId = valor;
    }
}
