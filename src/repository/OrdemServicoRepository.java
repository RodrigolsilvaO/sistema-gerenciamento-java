package repository;

import model.OrdemServico;
import model.StatusOrdem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repositorio responsavel pelo armazenamento e manipulacao das Ordens de Servico.
 *
 * Implementa a interface Repositorio (demonstrando polimorfismo via interface)
 * e utiliza ArrayList como estrutura de dados em memoria.
 *
 * Demonstra: Collections (ArrayList), Streams, Optional, e implementacao de interface.
 *
 * @author Rodrigo
 */
public class OrdemServicoRepository implements Repositorio<OrdemServico> {

    // Lista em memoria que armazena todas as ordens de servico
    private final List<OrdemServico> ordens;

    /**
     * Construtor que inicializa a lista vazia.
     */
    public OrdemServicoRepository() {
        this.ordens = new ArrayList<>();
    }

    /**
     * Adiciona uma nova OS ao repositorio.
     */
    @Override
    public void adicionar(OrdemServico ordem) {
        ordens.add(ordem);
    }

    /**
     * Busca uma OS pelo ID usando Stream e Optional.
     * Demonstra o uso de Stream.filter() e findFirst() retornando Optional.
     */
    @Override
    public Optional<OrdemServico> buscarPorId(int id) {
        return ordens.stream()
                .filter(os -> os.getId() == id)
                .findFirst();
    }

    /**
     * Retorna uma copia da lista de todas as OS (protege a lista original).
     */
    @Override
    public List<OrdemServico> listarTodos() {
        return new ArrayList<>(ordens);
    }

    /**
     * Atualiza uma OS existente substituindo-a na lista.
     */
    @Override
    public boolean atualizar(OrdemServico ordemAtualizada) {
        for (int i = 0; i < ordens.size(); i++) {
            if (ordens.get(i).getId() == ordemAtualizada.getId()) {
                ordens.set(i, ordemAtualizada);
                return true;
            }
        }
        return false;
    }

    /**
     * Remove uma OS pelo ID usando removeIf (metodo funcional de Collection).
     */
    @Override
    public boolean remover(int id) {
        return ordens.removeIf(os -> os.getId() == id);
    }

    /**
     * Retorna o tamanho atual do repositorio.
     */
    @Override
    public int tamanho() {
        return ordens.size();
    }

    // --- Metodos de busca especializados ---

    /**
     * Busca OS pelo nome do cliente (busca parcial, case-insensitive).
     * Demonstra uso de Stream com filter e collect.
     *
     * @param nomeCliente nome ou parte do nome do cliente
     * @return lista de OS que correspondem ao criterio
     */
    public List<OrdemServico> buscarPorCliente(String nomeCliente) {
        String termoBusca = nomeCliente.toLowerCase();
        return ordens.stream()
                .filter(os -> os.getCliente().getNome().toLowerCase().contains(termoBusca))
                .collect(Collectors.toList());
    }

    /**
     * Busca OS pelo nome do tecnico (busca parcial, case-insensitive).
     *
     * @param nomeTecnico nome ou parte do nome do tecnico
     * @return lista de OS que correspondem ao criterio
     */
    public List<OrdemServico> buscarPorTecnico(String nomeTecnico) {
        String termoBusca = nomeTecnico.toLowerCase();
        return ordens.stream()
                .filter(os -> os.getTecnico().getNome().toLowerCase().contains(termoBusca))
                .collect(Collectors.toList());
    }

    /**
     * Busca OS por status.
     *
     * @param status status desejado para filtro
     * @return lista de OS com o status informado
     */
    public List<OrdemServico> buscarPorStatus(StatusOrdem status) {
        return ordens.stream()
                .filter(os -> os.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Conta quantas OS estao abertas (ABERTA ou EM_ANDAMENTO).
     * Demonstra uso de Stream.count().
     *
     * @return quantidade de OS abertas
     */
    public long contarAbertas() {
        return ordens.stream()
                .filter(OrdemServico::isAberta)
                .count();
    }

    /**
     * Retorna as OS ordenadas por prioridade (maior prioridade primeiro).
     * Demonstra uso de Stream.sorted() com Comparator.
     *
     * @return lista de OS ordenada por prioridade decrescente
     */
    public List<OrdemServico> listarPorPrioridade() {
        return ordens.stream()
                .sorted((os1, os2) -> Integer.compare(
                        os2.getPrioridade().getNivel(),
                        os1.getPrioridade().getNivel()))
                .collect(Collectors.toList());
    }
}
