import model.*;
import repository.OrdemServicoRepository;
import service.OrdemServicoService;
import util.ConsoleUtils;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Classe principal do Sistema de Gerenciamento de Ordens de Servico.
 *
 * Esta classe contem o loop do menu principal e coordena as interacoes
 * do usuario com as funcionalidades do sistema.
 *
 * Projeto de portfolio demonstrando:
 * - POO (heranca, encapsulamento, polimorfismo, abstracao)
 * - Collections (ArrayList)
 * - Java Streams e Optional
 * - Enums com atributos
 * - Interface generica
 * - Formatacao de console
 * - Arquitetura em camadas (Model, Repository, Service)
 *
 * @author Rodrigo
 */
public class Main {

    // Scanner global para leitura do console
    private static final Scanner scanner = new Scanner(System.in);

    // Servico principal (camada de logica de negocio)
    private static OrdemServicoService service;

    /**
     * Metodo principal - ponto de entrada do programa.
     */
    public static void main(String[] args) {
        // Inicializa o repositorio e o servico
        OrdemServicoRepository repository = new OrdemServicoRepository();
        service = new OrdemServicoService(repository);

        // Carrega dados de exemplo para demonstracao
        service.carregarDadosExemplo();

        // Exibe o banner inicial
        ConsoleUtils.exibirBanner();
        ConsoleUtils.exibirMensagem("Dados de exemplo carregados: " + service.totalOrdens() + " OS(s) cadastradas.");

        // Loop principal do menu
        boolean executando = true;
        while (executando) {
            ConsoleUtils.exibirMenuPrincipal();

            int opcao = lerOpcaoMenu();

            switch (opcao) {
                case 1:
                    criarOrdem();
                    break;
                case 2:
                    listarTodasOrdens();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    atualizarStatus();
                    break;
                case 5:
                    editarDetalhes();
                    break;
                case 6:
                    removerOrdem();
                    break;
                case 7:
                    menuBusca();
                    break;
                case 8:
                    listarPorPrioridade();
                    break;
                case 9:
                    exibirEstatisticas();
                    break;
                case 0:
                    executando = false;
                    ConsoleUtils.exibirDespedida();
                    break;
                default:
                    ConsoleUtils.exibirErro("Opcao invalida! Escolha de 0 a 9.");
            }
        }

        scanner.close();
    }

    // =============================================
    // 1. CRIAR NOVA ORDEM DE SERVICO
    // =============================================

    /**
     * Fluxo para criar uma nova Ordem de Servico.
     * O usuario seleciona cliente, tecnico, prioridade e descreve o servico.
     */
    private static void criarOrdem() {
        ConsoleUtils.exibirTitulo("NOVA ORDEM DE SERVICO");

        // Exibe e seleciona o cliente
        System.out.println("   Selecione o Cliente:");
        List<Cliente> clientes = service.getClientes();
        for (int i = 0; i < clientes.size(); i++) {
            System.out.printf("   %d. %s%n", i + 1, clientes.get(i).exibirResumo());
        }

        int clienteOpcao = ConsoleUtils.lerInteiro(scanner, "Numero do cliente: ");
        if (clienteOpcao < 1 || clienteOpcao > clientes.size()) {
            ConsoleUtils.exibirErro("Cliente invalido. Operacao cancelada.");
            return;
        }

        // Exibe e seleciona o tecnico
        System.out.println();
        System.out.println("   Selecione o Tecnico:");
        List<Tecnico> tecnicos = service.getTecnicos();
        for (int i = 0; i < tecnicos.size(); i++) {
            System.out.printf("   %d. %s%n", i + 1, tecnicos.get(i).exibirResumo());
        }

        int tecnicoOpcao = ConsoleUtils.lerInteiro(scanner, "Numero do tecnico: ");
        if (tecnicoOpcao < 1 || tecnicoOpcao > tecnicos.size()) {
            ConsoleUtils.exibirErro("Tecnico invalido. Operacao cancelada.");
            return;
        }

        // Seleciona a prioridade
        System.out.println();
        System.out.println("   Selecione a Prioridade:");
        Prioridade[] prioridades = Prioridade.values();
        for (int i = 0; i < prioridades.length; i++) {
            System.out.printf("   %d. %s%n", i + 1, prioridades[i].getDescricao());
        }

        int prioridadeOpcao = ConsoleUtils.lerInteiro(scanner, "Numero da prioridade: ");
        Prioridade prioridade;
        try {
            prioridade = Prioridade.fromNumero(prioridadeOpcao);
        } catch (IllegalArgumentException e) {
            ConsoleUtils.exibirErro("Prioridade invalida. Operacao cancelada.");
            return;
        }

        // Le a descricao do servico
        String descricao = ConsoleUtils.lerString(scanner, "Descricao do servico: ");
        if (descricao.isEmpty()) {
            ConsoleUtils.exibirErro("Descricao nao pode ser vazia. Operacao cancelada.");
            return;
        }

        // Cria a OS
        OrdemServico novaOs = service.criarOrdem(descricao, prioridade,
                clienteOpcao - 1, tecnicoOpcao - 1);

        if (novaOs != null) {
            ConsoleUtils.exibirSucesso("Ordem de Servico #" + novaOs.getId() + " criada com sucesso!");
            System.out.println(novaOs.toDetalhes());
        } else {
            ConsoleUtils.exibirErro("Erro ao criar a Ordem de Servico.");
        }

        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 2. LISTAR TODAS AS ORDENS
    // =============================================

    /**
     * Lista todas as OS cadastradas em formato de tabela.
     */
    private static void listarTodasOrdens() {
        List<OrdemServico> ordens = service.listarTodas();
        ConsoleUtils.exibirTabelaOS(ordens, "TODAS AS ORDENS DE SERVICO");
        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 3. BUSCAR POR ID
    // =============================================

    /**
     * Busca e exibe os detalhes completos de uma OS pelo ID.
     */
    private static void buscarPorId() {
        ConsoleUtils.exibirTitulo("BUSCAR OS POR ID");

        int id = ConsoleUtils.lerInteiro(scanner, "Digite o ID da OS: ");
        if (id <= 0) {
            ConsoleUtils.exibirErro("ID invalido.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        Optional<OrdemServico> resultado = service.buscarPorId(id);

        if (resultado.isPresent()) {
            System.out.println();
            System.out.println(resultado.get().toDetalhes());
        } else {
            ConsoleUtils.exibirErro("Ordem de Servico #" + id + " nao encontrada.");
        }

        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 4. ATUALIZAR STATUS
    // =============================================

    /**
     * Permite ao usuario atualizar o status de uma OS.
     */
    private static void atualizarStatus() {
        ConsoleUtils.exibirTitulo("ATUALIZAR STATUS DA OS");

        int id = ConsoleUtils.lerInteiro(scanner, "Digite o ID da OS: ");
        if (id <= 0) {
            ConsoleUtils.exibirErro("ID invalido.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        // Verifica se a OS existe e mostra o status atual
        Optional<OrdemServico> resultado = service.buscarPorId(id);
        if (!resultado.isPresent()) {
            ConsoleUtils.exibirErro("Ordem de Servico #" + id + " nao encontrada.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        OrdemServico os = resultado.get();
        System.out.println("   Status atual: " + os.getStatus().getDescricao());
        System.out.println();

        // Exibe opcoes de status
        System.out.println("   Selecione o novo status:");
        StatusOrdem[] statusOpcoes = StatusOrdem.values();
        for (int i = 0; i < statusOpcoes.length; i++) {
            System.out.printf("   %d. %s%n", i + 1, statusOpcoes[i].getDescricao());
        }

        int statusOpcao = ConsoleUtils.lerInteiro(scanner, "Numero do status: ");
        StatusOrdem novoStatus;
        try {
            novoStatus = StatusOrdem.fromNumero(statusOpcao);
        } catch (IllegalArgumentException e) {
            ConsoleUtils.exibirErro("Status invalido. Operacao cancelada.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        String mensagem = service.atualizarStatus(id, novoStatus);
        if (mensagem.contains("atualizado")) {
            ConsoleUtils.exibirSucesso(mensagem);
        } else {
            ConsoleUtils.exibirErro(mensagem);
        }

        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 5. EDITAR DETALHES
    // =============================================

    /**
     * Permite ao usuario editar a descricao e observacoes de uma OS.
     */
    private static void editarDetalhes() {
        ConsoleUtils.exibirTitulo("EDITAR DETALHES DA OS");

        int id = ConsoleUtils.lerInteiro(scanner, "Digite o ID da OS: ");
        if (id <= 0) {
            ConsoleUtils.exibirErro("ID invalido.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        // Verifica se a OS existe e mostra os dados atuais
        Optional<OrdemServico> resultado = service.buscarPorId(id);
        if (!resultado.isPresent()) {
            ConsoleUtils.exibirErro("Ordem de Servico #" + id + " nao encontrada.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        OrdemServico os = resultado.get();
        System.out.println(os.toDetalhes());
        System.out.println();
        System.out.println("   (Deixe em branco para manter o valor atual)");

        String novaDescricao = ConsoleUtils.lerString(scanner, "Nova descricao: ");
        String novasObservacoes = ConsoleUtils.lerString(scanner, "Novas observacoes: ");

        // Passa null se vazio para manter o valor atual
        String mensagem = service.atualizarDetalhes(id,
                novaDescricao.isEmpty() ? null : novaDescricao,
                novasObservacoes.isEmpty() ? null : novasObservacoes);

        if (mensagem.contains("sucesso")) {
            ConsoleUtils.exibirSucesso(mensagem);
        } else {
            ConsoleUtils.exibirErro(mensagem);
        }

        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 6. REMOVER ORDEM
    // =============================================

    /**
     * Remove uma OS do sistema (com confirmacao).
     */
    private static void removerOrdem() {
        ConsoleUtils.exibirTitulo("REMOVER ORDEM DE SERVICO");

        int id = ConsoleUtils.lerInteiro(scanner, "Digite o ID da OS a remover: ");
        if (id <= 0) {
            ConsoleUtils.exibirErro("ID invalido.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        // Mostra a OS antes de remover
        Optional<OrdemServico> resultado = service.buscarPorId(id);
        if (!resultado.isPresent()) {
            ConsoleUtils.exibirErro("Ordem de Servico #" + id + " nao encontrada.");
            ConsoleUtils.pausar(scanner);
            return;
        }

        System.out.println(resultado.get().toDetalhes());

        // Pede confirmacao
        String confirmacao = ConsoleUtils.lerString(scanner,
                "Tem certeza que deseja remover? (S/N): ");

        if (confirmacao.equalsIgnoreCase("S")) {
            String mensagem = service.removerOrdem(id);
            if (mensagem.contains("sucesso")) {
                ConsoleUtils.exibirSucesso(mensagem);
            } else {
                ConsoleUtils.exibirErro(mensagem);
            }
        } else {
            ConsoleUtils.exibirMensagem("Operacao cancelada.");
        }

        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 7. MENU DE BUSCA
    // =============================================

    /**
     * Submenu com opcoes de busca por diferentes criterios.
     */
    private static void menuBusca() {
        boolean buscando = true;

        while (buscando) {
            ConsoleUtils.exibirMenuBusca();

            int opcao = lerOpcaoMenu();

            switch (opcao) {
                case 1:
                    buscarPorCliente();
                    break;
                case 2:
                    buscarPorTecnico();
                    break;
                case 3:
                    buscarPorStatus();
                    break;
                case 0:
                    buscando = false;
                    break;
                default:
                    ConsoleUtils.exibirErro("Opcao invalida!");
            }
        }
    }

    /**
     * Busca OS pelo nome do cliente.
     */
    private static void buscarPorCliente() {
        String nome = ConsoleUtils.lerString(scanner, "Nome do cliente: ");
        if (nome.isEmpty()) {
            ConsoleUtils.exibirErro("Nome nao pode ser vazio.");
            return;
        }

        List<OrdemServico> resultados = service.buscarPorCliente(nome);
        ConsoleUtils.exibirTabelaOS(resultados, "RESULTADO DA BUSCA - Cliente: " + nome);
        ConsoleUtils.pausar(scanner);
    }

    /**
     * Busca OS pelo nome do tecnico.
     */
    private static void buscarPorTecnico() {
        String nome = ConsoleUtils.lerString(scanner, "Nome do tecnico: ");
        if (nome.isEmpty()) {
            ConsoleUtils.exibirErro("Nome nao pode ser vazio.");
            return;
        }

        List<OrdemServico> resultados = service.buscarPorTecnico(nome);
        ConsoleUtils.exibirTabelaOS(resultados, "RESULTADO DA BUSCA - Tecnico: " + nome);
        ConsoleUtils.pausar(scanner);
    }

    /**
     * Busca OS por status.
     */
    private static void buscarPorStatus() {
        System.out.println("   Selecione o status:");
        StatusOrdem[] statusOpcoes = StatusOrdem.values();
        for (int i = 0; i < statusOpcoes.length; i++) {
            System.out.printf("   %d. %s%n", i + 1, statusOpcoes[i].getDescricao());
        }

        int opcao = ConsoleUtils.lerInteiro(scanner, "Numero do status: ");
        StatusOrdem status;
        try {
            status = StatusOrdem.fromNumero(opcao);
        } catch (IllegalArgumentException e) {
            ConsoleUtils.exibirErro("Status invalido.");
            return;
        }

        List<OrdemServico> resultados = service.buscarPorStatus(status);
        ConsoleUtils.exibirTabelaOS(resultados, "RESULTADO DA BUSCA - Status: " + status.getDescricao());
        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 8. LISTAR POR PRIORIDADE
    // =============================================

    /**
     * Lista todas as OS ordenadas por prioridade (maior primeiro).
     */
    private static void listarPorPrioridade() {
        List<OrdemServico> ordens = service.listarPorPrioridade();
        ConsoleUtils.exibirTabelaOS(ordens, "ORDENS POR PRIORIDADE (maior primeiro)");
        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // 9. ESTATISTICAS
    // =============================================

    /**
     * Exibe o painel de estatisticas do sistema.
     * Usa streams para contar OS por status.
     */
    private static void exibirEstatisticas() {
        int total = service.totalOrdens();
        long abertas = service.buscarPorStatus(StatusOrdem.ABERTA).size();
        long emAndamento = service.buscarPorStatus(StatusOrdem.EM_ANDAMENTO).size();
        long concluidas = service.buscarPorStatus(StatusOrdem.CONCLUIDA).size();
        long canceladas = service.buscarPorStatus(StatusOrdem.CANCELADA).size();

        ConsoleUtils.exibirEstatisticas(total, abertas, emAndamento, concluidas, canceladas);
        ConsoleUtils.pausar(scanner);
    }

    // =============================================
    // METODO AUXILIAR
    // =============================================

    /**
     * Le a opcao do menu com tratamento de erro.
     */
    private static int lerOpcaoMenu() {
        try {
            String entrada = scanner.nextLine().trim();
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
