package model;

/**
 * Enum que representa os niveis de prioridade de uma Ordem de Servico.
 *
 * A prioridade CRITICA_VIP e reservada para clientes corporativos
 * ou situacoes de emergencia na rede de telecomunicacoes.
 *
 * @author Rodrigo
 */
public enum Prioridade {

    BAIXA("Baixa", 1),
    MEDIA("Media", 2),
    ALTA("Alta", 3),
    CRITICA_VIP("Critica/VIP", 4);

    private final String descricao;
    private final int nivel;

    Prioridade(String descricao, int nivel) {
        this.descricao = descricao;
        this.nivel = nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getNivel() {
        return nivel;
    }

    /**
     * Retorna o enum a partir do numero (posicao ordinal + 1).
     *
     * @param numero numero de 1 a 4 correspondente a prioridade
     * @return a Prioridade correspondente
     * @throws IllegalArgumentException se o numero for invalido
     */
    public static Prioridade fromNumero(int numero) {
        if (numero < 1 || numero > values().length) {
            throw new IllegalArgumentException("Prioridade invalida: " + numero);
        }
        return values()[numero - 1];
    }

    @Override
    public String toString() {
        return descricao;
    }
}
