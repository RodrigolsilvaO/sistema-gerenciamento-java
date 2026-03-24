package model;

/**
 * Enum que representa os possiveis status de uma Ordem de Servico.
 *
 * Cada status possui uma descricao amigavel para exibicao no console.
 * O fluxo normal de uma OS e: ABERTA -> EM_ANDAMENTO -> CONCLUIDA
 * Uma OS pode ser CANCELADA a qualquer momento.
 *
 * @author Rodrigo
 */
public enum StatusOrdem {

    ABERTA("Aberta"),
    EM_ANDAMENTO("Em Andamento"),
    CONCLUIDA("Concluida"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusOrdem(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna o enum a partir do numero (posicao ordinal + 1).
     * Util para selecao no menu do console.
     *
     * @param numero numero de 1 a 4 correspondente ao status
     * @return o StatusOrdem correspondente
     * @throws IllegalArgumentException se o numero for invalido
     */
    public static StatusOrdem fromNumero(int numero) {
        if (numero < 1 || numero > values().length) {
            throw new IllegalArgumentException("Status invalido: " + numero);
        }
        return values()[numero - 1];
    }

    @Override
    public String toString() {
        return descricao;
    }
}
