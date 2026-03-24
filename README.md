# Sistema de Gerenciamento de Ordens de Servico - Telecom

Sistema console em Java para gerenciamento de Ordens de Servico (OS) voltado para o setor de telecomunicacoes. O projeto simula o fluxo de trabalho de abertura, acompanhamento e fechamento de chamados tecnicos, inspirado na experiencia profissional como tecnico de telecomunicacoes na Vivo.

## Sobre o Projeto

Este sistema permite o gerenciamento completo de ordens de servico, incluindo:

- **Criar** novas ordens de servico com cliente, tecnico responsavel e prioridade
- **Listar** todas as OS em formato de tabela ou ordenadas por prioridade
- **Buscar** OS por ID, nome do cliente, nome do tecnico ou status
- **Atualizar** status e detalhes das ordens de servico
- **Remover** ordens de servico concluidas ou canceladas
- **Estatisticas** com painel resumido do sistema

O sistema ja inicia com dados de exemplo para demonstracao imediata das funcionalidades.

## Tecnologias Utilizadas

- **Java 8** (SE - Standard Edition)
- **Collections Framework** (ArrayList)
- **Java Streams API** (filter, collect, count, sorted)
- **Optional** para tratamento seguro de valores nulos
- **Enums** com atributos e metodos personalizados
- **Interface generica** com Generics

Nenhum framework externo foi utilizado. O projeto compila e executa com o JDK puro.

## Conceitos de POO Demonstrados

| Conceito | Onde e aplicado |
|---|---|
| **Heranca** | `Cliente` e `Tecnico` herdam de `Pessoa` (classe abstrata) |
| **Encapsulamento** | Atributos privados com getters/setters em todas as classes |
| **Polimorfismo** | Metodo `exibirResumo()` implementado de forma diferente em cada subclasse |
| **Abstracao** | Classe abstrata `Pessoa` e interface `Repositorio<T>` |
| **Composicao** | `OrdemServico` possui `Cliente` e `Tecnico` |

## Estrutura do Projeto

```
sistema-gerenciamento-java/
├── src/
│   ├── model/                        # Camada de modelo (entidades)
│   │   ├── Pessoa.java               # Classe abstrata base
│   │   ├── Cliente.java              # Entidade Cliente (herda de Pessoa)
│   │   ├── Tecnico.java              # Entidade Tecnico (herda de Pessoa)
│   │   ├── OrdemServico.java         # Entidade principal - Ordem de Servico
│   │   ├── StatusOrdem.java          # Enum de status (ABERTA, EM_ANDAMENTO, etc.)
│   │   └── Prioridade.java           # Enum de prioridade (BAIXA a CRITICA_VIP)
│   │
│   ├── repository/                   # Camada de acesso a dados
│   │   ├── Repositorio.java          # Interface generica CRUD
│   │   └── OrdemServicoRepository.java # Implementacao com ArrayList
│   │
│   ├── service/                      # Camada de logica de negocio
│   │   └── OrdemServicoService.java  # Regras de negocio e validacoes
│   │
│   ├── util/                         # Utilitarios
│   │   └── ConsoleUtils.java         # Formatacao e exibicao no console
│   │
│   └── Main.java                     # Ponto de entrada e menu principal
│
├── .gitignore
└── README.md
```

A arquitetura segue o padrao de separacao em camadas:
- **Model**: Entidades e enums que representam o dominio
- **Repository**: Responsavel pelo armazenamento e recuperacao dos dados
- **Service**: Contem as regras de negocio e validacoes
- **Util**: Classes auxiliares reutilizaveis

## Como Compilar e Executar

### Pre-requisitos
- JDK 8 ou superior instalado
- Variavel de ambiente `JAVA_HOME` configurada (ou `javac`/`java` no PATH)

### Compilacao

```bash
# Na raiz do projeto, compilar todos os arquivos Java
javac -d out src/model/*.java src/repository/*.java src/service/*.java src/util/*.java src/Main.java
```

### Execucao

```bash
# Executar a classe principal
java -cp out Main
```

### Compilacao e Execucao (comando unico)

```bash
javac -d out src/model/*.java src/repository/*.java src/service/*.java src/util/*.java src/Main.java && java -cp out Main
```

## Demonstracao

### Tela Inicial
Ao iniciar, o sistema exibe um banner de boas-vindas e carrega automaticamente 6 ordens de servico de exemplo com diferentes status e prioridades.

### Menu Principal
O menu oferece 9 opcoes numeradas para navegar pelas funcionalidades do CRUD, busca e estatisticas.

### Listagem em Tabela
As ordens de servico sao exibidas em formato de tabela com colunas alinhadas mostrando ID, descricao, status, prioridade, cliente e tecnico responsavel.

### Detalhes da OS
Ao buscar por ID, o sistema exibe uma ficha completa com todas as informacoes da ordem, incluindo dados do cliente, tecnico, datas e observacoes.

### Painel de Estatisticas
Exibe um resumo com a contagem de OS por status e a taxa de conclusao calculada.

## Regras de Negocio

- Toda OS nasce com status **ABERTA**
- O fluxo de status segue: `ABERTA` -> `EM_ANDAMENTO` -> `CONCLUIDA`
- Uma OS pode ser **CANCELADA** a qualquer momento (exceto se ja concluida)
- Nao e permitido voltar o status de uma OS (ex: de EM_ANDAMENTO para ABERTA)
- So e possivel remover OS com status CONCLUIDA ou CANCELADA
- A data de fechamento e registrada automaticamente ao concluir ou cancelar

## O Que Eu Aprendi

Desenvolvendo este projeto, pude praticar e consolidar conhecimentos em:

- **Programacao Orientada a Objetos**: Como estruturar um sistema real usando heranca, polimorfismo e encapsulamento, entendendo quando e por que usar cada conceito
- **Collections e Streams**: Manipulacao de listas com ArrayList e uso da API de Streams para filtrar, ordenar e contar elementos de forma declarativa
- **Optional**: Tratamento seguro de valores que podem nao existir, evitando NullPointerException
- **Enums avancados**: Criacao de enums com atributos, construtores e metodos, indo alem de simples constantes
- **Interfaces e Generics**: Definicao de contratos com interface generica `Repositorio<T>`, permitindo reuso e extensibilidade
- **Arquitetura em camadas**: Separacao de responsabilidades entre Model, Repository, Service e UI, facilitando manutencao e testes
- **Boas praticas**: Nomeacao consistente, comentarios uteis, validacao de entrada e tratamento de erros

---

Desenvolvido por **Rodrigo** | Projeto de Portfolio Java
