package util;

import model.OrdemServico;

import java.util.List;
import java.util.Scanner;

/**
 * Classe utilitaria para operacoes de exibicao no console.
 *
 * Centraliza toda a formatacao visual do sistema, mantendo o
 * codigo da Main mais limpo e organizado.
 *
 * @author Rodrigo
 */
public class ConsoleUtils {

    // Largura padrao do menu para alinhamento
    private static final int LARGURA_MENU = 56;

    // Caracteres para bordas do menu
    private static final String BORDA_TOPO = "+" + repitir("-", LARGURA_MENU - 2) + "+";
    private static final String BORDA_VAZIA = "|" + repitir(" ", LARGURA_MENU - 2) + "|";

    /**
     * Exibe o banner de boas-vindas do sistema.
     */
    public static void exibirBanner() {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("SISTEMA DE GERENCIAMENTO", LARGURA_MENU));
        System.out.println(centralizar("ORDENS DE SERVICO - TELECOM", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("Gestao de OS para telecomunicacoes", LARGURA_MENU));
        System.out.println(centralizar("v1.0.0", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.println();
    }

    /**
     * Exibe o menu principal do sistema.
     */
    public static void exibirMenuPrincipal() {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("MENU PRINCIPAL", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.println("|  1. Criar nova Ordem de Servico          |");
        System.out.println("|  2. Listar todas as OS                   |");
        System.out.println("|  3. Buscar OS por ID                     |");
        System.out.println("|  4. Atualizar status da OS               |");
        System.out.println("|  5. Editar detalhes da OS                |");
        System.out.println("|  6. Remover OS                           |");
        System.out.println("|  7. Buscar OS (Cliente/Tecnico/Status)   |");
        System.out.println("|  8. Listar OS por Prioridade             |");
        System.out.println("|  9. Painel de Estatisticas               |");
        System.out.println("|  0. Sair do sistema                      |");
        System.out.println(BORDA_TOPO);
        System.out.print("   Escolha uma opcao: ");
    }

    /**
     * Exibe o submenu de busca.
     */
    public static void exibirMenuBusca() {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("BUSCAR ORDEM DE SERVICO", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.println("|  1. Buscar por nome do Cliente           |");
        System.out.println("|  2. Buscar por nome do Tecnico           |");
        System.out.println("|  3. Buscar por Status                    |");
        System.out.println("|  0. Voltar                               |");
        System.out.println(BORDA_TOPO);
        System.out.print("   Escolha uma opcao: ");
    }

    /**
     * Exibe uma lista de OS em formato de tabela.
     *
     * @param ordens lista de ordens a serem exibidas
     * @param titulo titulo da listagem
     */
    public static void exibirTabelaOS(List<OrdemServico> ordens, String titulo) {
        System.out.println();

        if (ordens.isEmpty()) {
            exibirMensagem("Nenhuma Ordem de Servico encontrada.");
            return;
        }

        String cabecalho = String.format("| %-4s | %-30s | %-14s | %-12s | %-20s | %-20s |",
                "ID", "Descricao", "Status", "Prioridade", "Cliente", "Tecnico");
        String separador = "+" + repitir("-", 6) + "+"
                + repitir("-", 32) + "+"
                + repitir("-", 16) + "+"
                + repitir("-", 14) + "+"
                + repitir("-", 22) + "+"
                + repitir("-", 22) + "+";

        System.out.println("  " + titulo + " (" + ordens.size() + " registro(s))");
        System.out.println(separador);
        System.out.println(cabecalho);
        System.out.println(separador);

        for (OrdemServico os : ordens) {
            System.out.println(os.toResumo());
        }

        System.out.println(separador);
    }

    /**
     * Exibe o painel de estatisticas do sistema.
     */
    public static void exibirEstatisticas(int total, long abertas, long emAndamento,
                                           long concluidas, long canceladas) {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("PAINEL DE ESTATISTICAS", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.printf("|  Total de OS cadastradas: %-27d|%n", total);
        System.out.printf("|  OS Abertas:              %-27d|%n", abertas);
        System.out.printf("|  OS Em Andamento:         %-27d|%n", emAndamento);
        System.out.printf("|  OS Concluidas:           %-27d|%n", concluidas);
        System.out.printf("|  OS Canceladas:           %-27d|%n", canceladas);
        System.out.println(BORDA_TOPO);

        if (total > 0) {
            double taxaConclusao = (concluidas * 100.0) / total;
            System.out.printf("|  Taxa de conclusao: %5.1f%%                   |%n", taxaConclusao);
            System.out.println(BORDA_TOPO);
        }
    }

    /**
     * Exibe uma mensagem formatada com bordas.
     *
     * @param mensagem texto a ser exibido
     */
    public static void exibirMensagem(String mensagem) {
        System.out.println();
        System.out.println("  >>> " + mensagem);
        System.out.println();
    }

    /**
     * Exibe uma mensagem de sucesso.
     */
    public static void exibirSucesso(String mensagem) {
        System.out.println();
        System.out.println("  [OK] " + mensagem);
        System.out.println();
    }

    /**
     * Exibe uma mensagem de erro.
     */
    public static void exibirErro(String mensagem) {
        System.out.println();
        System.out.println("  [ERRO] " + mensagem);
        System.out.println();
    }

    /**
     * Exibe um titulo de secao.
     */
    public static void exibirTitulo(String titulo) {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar(titulo, LARGURA_MENU));
        System.out.println(BORDA_TOPO);
    }

    /**
     * Exibe mensagem de despedida ao sair do sistema.
     */
    public static void exibirDespedida() {
        System.out.println();
        System.out.println(BORDA_TOPO);
        System.out.println(centralizar("Obrigado por usar o sistema!", LARGURA_MENU));
        System.out.println(centralizar("Ate a proxima!", LARGURA_MENU));
        System.out.println(BORDA_TOPO);
        System.out.println();
    }

    /**
     * Le um inteiro do usuario com tratamento de erro.
     *
     * @param scanner  scanner de entrada
     * @param mensagem mensagem de prompt
     * @return o inteiro lido, ou -1 em caso de erro
     */
    public static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print("   " + mensagem);
        try {
            String entrada = scanner.nextLine().trim();
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Le uma string do usuario.
     *
     * @param scanner  scanner de entrada
     * @param mensagem mensagem de prompt
     * @return a string lida
     */
    public static String lerString(Scanner scanner, String mensagem) {
        System.out.print("   " + mensagem);
        return scanner.nextLine().trim();
    }

    /**
     * Pausa a execucao e aguarda o usuario pressionar Enter.
     */
    public static void pausar(Scanner scanner) {
        System.out.print("   Pressione Enter para continuar...");
        scanner.nextLine();
    }

    // --- Metodos auxiliares privados ---

    /**
     * Centraliza um texto dentro de uma largura, com bordas '|'.
     */
    private static String centralizar(String texto, int largura) {
        int espacoDisponivel = largura - 2; // descontar as bordas '|'
        int padding = (espacoDisponivel - texto.length()) / 2;
        if (padding < 0) padding = 0;

        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < padding; i++) sb.append(' ');
        sb.append(texto);
        // Preenche o restante com espacos ate a borda direita
        while (sb.length() < largura - 1) sb.append(' ');
        sb.append('|');

        return sb.toString();
    }

    /**
     * Repete um caractere N vezes.
     *
     * @param caractere string a ser repetida
     * @param vezes     numero de repeticoes
     * @return string repetida
     */
    private static String repitir(String caractere, int vezes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            sb.append(caractere);
        }
        return sb.toString();
    }
}
