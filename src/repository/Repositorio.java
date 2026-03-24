package repository;

import java.util.List;
import java.util.Optional;

/**
 * Interface generica que define o contrato para operacoes de repositorio.
 *
 * Demonstra o uso de Generics e interfaces em Java.
 * Qualquer repositorio do sistema deve implementar estas operacoes basicas (CRUD).
 *
 * @param <T> tipo da entidade gerenciada pelo repositorio
 * @author Rodrigo
 */
public interface Repositorio<T> {

    /**
     * Adiciona um novo item ao repositorio.
     *
     * @param item item a ser adicionado
     */
    void adicionar(T item);

    /**
     * Busca um item pelo seu ID.
     *
     * @param id identificador unico do item
     * @return Optional contendo o item, ou vazio se nao encontrado
     */
    Optional<T> buscarPorId(int id);

    /**
     * Retorna todos os itens do repositorio.
     *
     * @return lista com todos os itens
     */
    List<T> listarTodos();

    /**
     * Atualiza um item existente no repositorio.
     *
     * @param item item com os dados atualizados
     * @return true se o item foi atualizado, false se nao encontrado
     */
    boolean atualizar(T item);

    /**
     * Remove um item pelo seu ID.
     *
     * @param id identificador unico do item a ser removido
     * @return true se o item foi removido, false se nao encontrado
     */
    boolean remover(int id);

    /**
     * Retorna a quantidade de itens no repositorio.
     *
     * @return numero total de itens
     */
    int tamanho();
}
