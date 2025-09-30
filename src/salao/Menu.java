package salao;

import java.util.InputMismatchException;
import java.util.Scanner;

import salao.controller.ServicoController;
import salao.model.Corte;
import salao.model.Manicure;
import salao.model.Servico;
import salao.util.Cores;

public class Menu {

    private static final Scanner leia = new Scanner(System.in);
    private static final ServicoController servicoController = new ServicoController();

    public static void main(String[] args) {

        int opcao;

        criarServicosTeste();

        while (true) {

            System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + Cores.ANSI_CYAN_BACKGROUND
                    + "*****************************************************");
            System.out.println("                                                     ");
            System.out.println("                  SALÃO BELA FLOR                    ");
            System.out.println("                                                     ");
            System.out.println("*****************************************************");
            System.out.println("                                                     ");
            System.out.println("            1 - Cadastrar Serviço                    ");
            System.out.println("            2 - Listar Serviços                      ");
            System.out.println("            3 - Consultar Serviço por ID             ");
            System.out.println("            4 - Atualizar Serviço                    ");
            System.out.println("            5 - Deletar Serviço                      ");
            System.out.println("            0 - Sair                                 ");
            System.out.println("                                                     ");
            System.out.println("*****************************************************");
            System.out.print("Entre com a opção desejada: " + Cores.TEXT_RESET);

            try {
                opcao = leia.nextInt();
                leia.nextLine();
            } catch (InputMismatchException e) {
                opcao = -1;
                System.out.println("\nDigite um número inteiro válido!");
                leia.nextLine();
            }

            if (opcao == 0) {
                sobre();
                System.out.println("\nObrigado por escolher o Salão Bela Flor!");
                leia.close();
                System.exit(0);
            }

            switch (opcao) {
                case 1 -> {
                    System.out.println(Cores.TEXT_WHITE + "Cadastrar Serviço\n\n");
                    cadastrarServico();
                    keyPress();
                }
                case 2 -> {
                    System.out.println(Cores.TEXT_WHITE + "Listar todos os Serviços\n\n");
                    listarServicos();
                    keyPress();
                }
                case 3 -> {
                    System.out.println(Cores.TEXT_WHITE + "Consultar dados do Serviço - por ID\n\n");
                    procurarServicoPorId();
                    keyPress();
                }
                case 4 -> {
                    System.out.println(Cores.TEXT_WHITE + "Atualizar dados do Serviço\n\n");
                    atualizarServico();
                    keyPress();
                }
                case 5 -> {
                    System.out.println(Cores.TEXT_WHITE + "Deletar Serviço\n\n");
                    deletarServico();
                    keyPress();
                }
                default -> {
                    System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
                    keyPress();
                }
            }
        }
    }

    public static void sobre() {
        System.out.println("\n*********************************************************");
        System.out.println("Projeto Desenvolvido por: Thalita Lima");
        System.out.println("Salão Bela Flor - sua beleza é nossa prioridade!");
        System.out.println("*********************************************************");
    }

    public static void keyPress() {
        System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
        leia.nextLine();
    }

    private static void criarServicosTeste() {
        servicoController.criarServico(new Corte(1, "Corte Feminino", 50.0, "Cabelo Longo"));
        servicoController.criarServico(new Manicure(2, "Manicure Básica", 30.0, false));
    }

    private static void listarServicos() {
        servicoController.listarTodos();
    }

    private static void cadastrarServico() {
        System.out.print("Digite o ID do serviço: ");
        int id = leia.nextInt();
        leia.nextLine();

        System.out.print("Digite o nome do serviço: ");
        String nome = leia.nextLine();

        System.out.print("Digite o preço: ");
        double preco = leia.nextDouble();
        leia.nextLine();

        System.out.print("Escolha o tipo: 1 - Corte | 2 - Manicure: ");
        int tipo = leia.nextInt();
        leia.nextLine();

        Servico servico = null;

        switch (tipo) {
            case 1 -> {
                System.out.print("Informe o tipo de corte: ");
                String corteTipo = leia.nextLine();
                servico = new Corte(id, nome, preco, corteTipo);
            }
            case 2 -> {
                System.out.print("Possui alongamento? (true/false): ");
                boolean alongamento = leia.nextBoolean();
                servico = new Manicure(id, nome, preco, alongamento);
            }
            default -> System.out.println(Cores.TEXT_RED + "Tipo inválido!" + Cores.TEXT_RESET);
        }

        if (servico != null) {
            servicoController.criarServico(servico);
        }
    }

    private static void procurarServicoPorId() {
        System.out.print("Digite o Id do serviço: ");
        int id = leia.nextInt();
        leia.nextLine();

        servicoController.consultarPorId(id);
    }

    private static void deletarServico() {
        System.out.print("Digite o Id do serviço: ");
        int id = leia.nextInt();
        leia.nextLine();

        Servico servico = servicoController.buscarPorId(id);

        if (servico != null) {
            System.out.print("\nTem certeza que deseja excluir o serviço? (S/N): ");
            String confirmacao = leia.nextLine();

            if (confirmacao.equalsIgnoreCase("S")) {
                servicoController.deletarServico(id);
            } else {
                System.out.println("\nOperação cancelada!");
            }
        } else {
            System.out.printf("\nO serviço Id %d não foi encontrado!", id);
        }
    }

    private static void atualizarServico() {
        System.out.print("Digite o Id do serviço: ");
        int id = leia.nextInt();
        leia.nextLine();

        Servico servico = servicoController.buscarPorId(id);

        if (servico != null) {
            String nome = servico.getNome();
            double preco = servico.getPreco();

            System.out.printf("Nome atual: %s\nDigite o novo nome (Enter para manter): ", nome);
            String entrada = leia.nextLine();
            nome = entrada.isEmpty() ? nome : entrada;

            System.out.printf("Preço atual: %.2f\nDigite o novo preço (Enter para manter): ", preco);
            entrada = leia.nextLine();
            preco = entrada.isEmpty() ? preco : Double.parseDouble(entrada.replace(",", "."));

            if (servico instanceof Corte corte) {
                String tipoAtual = corte.getTipo();
                System.out.printf("Tipo atual: %s\nDigite o novo tipo de corte (Enter para manter): ", tipoAtual);
                entrada = leia.nextLine();
                String novoTipo = entrada.isEmpty() ? tipoAtual : entrada;

                servicoController.atualizarServico(new Corte(id, nome, preco, novoTipo));
            } else if (servico instanceof Manicure mani) {
                boolean alongamentoAtual = mani.isComAlongamento();
                System.out.printf("Alongamento atual: %s\nDigite true/false (Enter para manter): ",
                        alongamentoAtual ? "com alongamento" : "sem alongamento");
                entrada = leia.nextLine();
                boolean novoAlongamento = entrada.isEmpty() ? alongamentoAtual : Boolean.parseBoolean(entrada);

                servicoController.atualizarServico(new Manicure(id, nome, preco, novoAlongamento));
            }
        } else {
            System.out.printf("\nO serviço número %d não foi encontrado!", id);
        }
    }
}
