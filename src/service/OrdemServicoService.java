package service;

import model.*;
import repository.OrdemServicoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Camada de servico que contem a logica de negocio das Ordens de Servico.
 *
 * Separa as regras de negocio do repositorio (acesso a dados) e da
 * interface com o usuario (Main). Essa separacao e um principio
 * fundamental de arquitetura limpa.
 *
 * Tambem gerencia as listas de clientes e tecnicos disponiveis.
 *
 * @author Rodrigo
 */
public class OrdemServicoService {

    private final OrdemServicoRepository repository;
    private final List<Cliente> clientes;
    private final List<Tecnico> tecnicos;

    /**
     * Construtor que recebe o repositorio e inicializa as listas auxiliares.
     *
     * @param repository repositorio de ordens de servico
     */
    public OrdemServicoService(OrdemServicoRepository repository) {
        this.repository = repository;
        this.clientes = new ArrayList<>();
        this.tecnicos = new ArrayList<>();
    }

    // =============================================
    // OPERACOES CRUD - Ordens de Servico
    // =============================================

    /**
     * Cria uma nova Ordem de Servico.
     *
     * @param descricao     descricao do servico
     * @param prioridade    prioridade da OS
     * @param clienteIndex  indice do cliente na lista (0-based)
     * @param tecnicoIndex  indice do tecnico na lista (0-based)
     * @return a OS criada, ou null se os indices forem invalidos
     */
    public OrdemServico criarOrdem(String descricao, Prioridade prioridade,
                                    int clienteIndex, int tecnicoIndex) {
        // Valida os indices antes de criar
        if (clienteIndex < 0 || clienteIndex >= clientes.size()) {
            return null;
        }
        if (tecnicoIndex < 0 || tecnicoIndex >= tecnicos.size()) {
            return null;
        }

        Cliente cliente = clientes.get(clienteIndex);
        Tecnico tecnico = tecnicos.get(tecnicoIndex);

        OrdemServico novaOrdem = new OrdemServico(descricao, prioridade, cliente, tecnico);
        repository.adicionar(novaOrdem);
        return novaOrdem;
    }

    /**
     * Busca uma OS por ID.
     *
     * @param id ID da OS
     * @return Optional com a OS encontrada
     */
    public Optional<OrdemServico> buscarPorId(int id) {
        return repository.buscarPorId(id);
    }

    /**
     * Lista todas as OS.
     */
    public List<OrdemServico> listarTodas() {
        return repository.listarTodos();
    }

    /**
     * Lista todas as OS ordenadas por prioridade.
     */
    public List<OrdemServico> listarPorPrioridade() {
        return repository.listarPorPrioridade();
    }

    /**
     * Atualiza o status de uma OS aplicando regras de negocio.
     *
     * Regras:
     * - Nao permite alterar OS ja concluida ou cancelada
     * - Nao permite voltar o status (ex: de EM_ANDAMENTO para ABERTA)
     *
     * @param id     ID da OS a ser atualizada
     * @param novoStatus novo status desejado
     * @return mensagem descrevendo o resultado da operacao
     */
    public String atualizarStatus(int id, StatusOrdem novoStatus) {
        Optional<OrdemServico> optional = repository.buscarPorId(id);

        if (!optional.isPresent()) {
            return "Ordem de Servico #" + id + " nao encontrada.";
        }

        OrdemServico ordem = optional.get();

        // Regra: nao alterar OS ja finalizada
        if (ordem.getStatus() == StatusOrdem.CONCLUIDA) {
            return "Nao e possivel alterar uma OS ja concluida.";
        }
        if (ordem.getStatus() == StatusOrdem.CANCELADA) {
            return "Nao e possivel alterar uma OS cancelada.";
        }

        // Regra: nao permitir voltar status (exceto cancelar, que pode sempre)
        if (novoStatus != StatusOrdem.CANCELADA
                && novoStatus.ordinal() <= ordem.getStatus().ordinal()) {
            return "Nao e possivel voltar o status da OS. Status atual: "
                    + ordem.getStatus().getDescricao();
        }

        ordem.setStatus(novoStatus);
        repository.atualizar(ordem);

        return "Status da OS #" + id + " atualizado para: " + novoStatus.getDescricao();
    }

    /**
     * Atualiza a descricao e observacoes de uma OS.
     *
     * @param id           ID da OS
     * @param descricao    nova descricao (null para manter a atual)
     * @param observacoes  novas observacoes (null para manter as atuais)
     * @return mensagem descrevendo o resultado
     */
    public String atualizarDetalhes(int id, String descricao, String observacoes) {
        Optional<OrdemServico> optional = repository.buscarPorId(id);

        if (!optional.isPresent()) {
            return "Ordem de Servico #" + id + " nao encontrada.";
        }

        OrdemServico ordem = optional.get();

        if (descricao != null && !descricao.trim().isEmpty()) {
            ordem.setDescricao(descricao.trim());
        }
        if (observacoes != null && !observacoes.trim().isEmpty()) {
            ordem.setObservacoes(observacoes.trim());
        }

        repository.atualizar(ordem);
        return "OS #" + id + " atualizada com sucesso!";
    }

    /**
     * Remove uma OS pelo ID.
     * Regra: so permite remover OS canceladas ou concluidas.
     *
     * @param id ID da OS a ser removida
     * @return mensagem descrevendo o resultado
     */
    public String removerOrdem(int id) {
        Optional<OrdemServico> optional = repository.buscarPorId(id);

        if (!optional.isPresent()) {
            return "Ordem de Servico #" + id + " nao encontrada.";
        }

        OrdemServico ordem = optional.get();

        // Regra: so permite excluir OS que nao estejam em andamento
        if (ordem.isAberta()) {
            return "Nao e possivel remover uma OS em aberto ou em andamento. "
                    + "Cancele ou conclua a OS antes de remover.";
        }

        repository.remover(id);
        return "OS #" + id + " removida com sucesso!";
    }

    // =============================================
    // OPERACOES DE BUSCA
    // =============================================

    /**
     * Busca OS pelo nome do cliente.
     */
    public List<OrdemServico> buscarPorCliente(String nomeCliente) {
        return repository.buscarPorCliente(nomeCliente);
    }

    /**
     * Busca OS pelo nome do tecnico.
     */
    public List<OrdemServico> buscarPorTecnico(String nomeTecnico) {
        return repository.buscarPorTecnico(nomeTecnico);
    }

    /**
     * Busca OS por status.
     */
    public List<OrdemServico> buscarPorStatus(StatusOrdem status) {
        return repository.buscarPorStatus(status);
    }

    // =============================================
    // ESTATISTICAS
    // =============================================

    /**
     * Retorna o total de OS no sistema.
     */
    public int totalOrdens() {
        return repository.tamanho();
    }

    /**
     * Retorna a quantidade de OS abertas.
     */
    public long ordensAbertas() {
        return repository.contarAbertas();
    }

    // =============================================
    // GERENCIAMENTO DE CLIENTES E TECNICOS
    // =============================================

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void adicionarTecnico(Tecnico tecnico) {
        tecnicos.add(tecnico);
    }

    public List<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public List<Tecnico> getTecnicos() {
        return new ArrayList<>(tecnicos);
    }

    // =============================================
    // DADOS DE EXEMPLO
    // =============================================

    /**
     * Carrega dados de exemplo para demonstracao do sistema.
     * Cria clientes, tecnicos e algumas OS com diferentes status.
     */
    public void carregarDadosExemplo() {
        // --- Clientes ---
        Cliente c1 = new Cliente("Maria Silva", "(11) 98765-4321",
                "maria.silva@email.com", "123.456.789-00",
                "Rua das Flores, 123 - Vila Mariana, SP");
        Cliente c2 = new Cliente("Joao Pereira", "(11) 91234-5678",
                "joao.p@email.com", "987.654.321-00",
                "Av. Paulista, 1000 - Bela Vista, SP");
        Cliente c3 = new Cliente("Ana Costa", "(21) 99876-5432",
                "ana.costa@email.com", "456.789.123-00",
                "Rua do Comercio, 50 - Centro, RJ");
        Cliente c4 = new Cliente("Carlos Mendes", "(11) 94567-8901",
                "carlos.m@empresa.com", "321.654.987-00",
                "Av. Industrial, 500 - Mooca, SP");
        Cliente c5 = new Cliente("Empresa TechCorp LTDA", "(11) 3456-7890",
                "suporte@techcorp.com", "12.345.678/0001-90",
                "Rua da Tecnologia, 200 - Alphaville, SP");

        clientes.add(c1);
        clientes.add(c2);
        clientes.add(c3);
        clientes.add(c4);
        clientes.add(c5);

        // --- Tecnicos ---
        Tecnico t1 = new Tecnico("Roberto Santos", "(11) 97777-1111",
                "roberto.s@vivo.com.br", "TEC-001", "Fibra Optica");
        Tecnico t2 = new Tecnico("Fernando Lima", "(11) 97777-2222",
                "fernando.l@vivo.com.br", "TEC-002", "Rede Movel 4G/5G");
        Tecnico t3 = new Tecnico("Patricia Alves", "(11) 97777-3333",
                "patricia.a@vivo.com.br", "TEC-003", "TV por Assinatura");
        Tecnico t4 = new Tecnico("Lucas Oliveira", "(21) 97777-4444",
                "lucas.o@vivo.com.br", "TEC-004", "Banda Larga VDSL");

        tecnicos.add(t1);
        tecnicos.add(t2);
        tecnicos.add(t3);
        tecnicos.add(t4);

        // --- Ordens de Servico de Exemplo ---

        // OS 1: Instalacao de fibra - Concluida
        OrdemServico os1 = new OrdemServico(
                "Instalacao de Fibra Optica 300Mbps",
                Prioridade.MEDIA, c1, t1);
        os1.setStatus(StatusOrdem.CONCLUIDA);
        os1.setObservacoes("Instalacao realizada com sucesso. Cliente satisfeito.");
        repository.adicionar(os1);

        // OS 2: Problema de conexao - Em andamento
        OrdemServico os2 = new OrdemServico(
                "Queda frequente de conexao internet",
                Prioridade.ALTA, c2, t1);
        os2.setStatus(StatusOrdem.EM_ANDAMENTO);
        os2.setObservacoes("Identificado problema no splitter do predio.");
        repository.adicionar(os2);

        // OS 3: Instalacao de TV - Aberta
        OrdemServico os3 = new OrdemServico(
                "Instalacao Vivo TV - Pacote Familia",
                Prioridade.BAIXA, c3, t3);
        os3.setObservacoes("Cliente solicitou instalacao para sabado.");
        repository.adicionar(os3);

        // OS 4: Rede corporativa - Critica VIP
        OrdemServico os4 = new OrdemServico(
                "Link dedicado fora do ar - sede principal",
                Prioridade.CRITICA_VIP, c5, t2);
        os4.setStatus(StatusOrdem.EM_ANDAMENTO);
        os4.setObservacoes("URGENTE: Cliente corporativo sem comunicacao.");
        repository.adicionar(os4);

        // OS 5: Melhoria de velocidade - Aberta
        OrdemServico os5 = new OrdemServico(
                "Upgrade de velocidade 100Mbps para 500Mbps",
                Prioridade.BAIXA, c4, t4);
        repository.adicionar(os5);

        // OS 6: Reparo cancelado
        OrdemServico os6 = new OrdemServico(
                "Reparo de linha fixa com ruido",
                Prioridade.MEDIA, c1, t4);
        os6.setStatus(StatusOrdem.CANCELADA);
        os6.setObservacoes("Cliente cancelou - migrou para plano somente celular.");
        repository.adicionar(os6);
    }
}
