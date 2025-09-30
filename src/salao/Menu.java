package salao;

import java.util.InputMismatchException;
import java.util.Scanner;

import salao.model.Corte;
import salao.model.Manicure;
import salao.model.Servico;
import salao.util.Cores;

public class Menu {

    public static void main(String[] args) {

        // Teste temporário
        Servico corte = new Corte(1, "Corte Feminino", 50.0, "Cabelo Longo");
        Servico manicure = new Manicure(2, "Manicure Básica", 30.0, false);

        corte.exibirDetalhes();
        manicure.exibirDetalhes();

        Scanner leia = new Scanner(System.in);
        int opcao;

        while (true) {

            System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + Cores.ANSI_CYAN_BACKGROUND
                    + "*****************************************************" + Cores.TEXT_RESET);
            System.out.println("                                                     ");
            System.out.println("         SALÃO BELA FLOR                             ");
            System.out.println("                                                     ");
            System.out.println("*****************************************************");
            System.out.println("                                                     ");
            System.out.println("            1 - Marcar Horário                       ");
            System.out.println("            2 - Listar Serviços                      ");
            System.out.println("            3 - Consultar preço de um serviço        ");
            System.out.println("            4 - Cancelar agendamento                 ");
            System.out.println("            5 - Apagar Produto                       ");
            System.out.println("            0 - Sair                                 ");
            System.out.println("                                                     ");
            System.out.println("*****************************************************");
            System.out.println("Entre com a opção desejada:                          ");
            System.out.println("                                                     " + Cores.TEXT_RESET);

            try {
                opcao = leia.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\nDigite um número inteiro válido!");
                leia.nextLine(); // limpa o buffer
                opcao = -1;
            }

            leia.nextLine(); // limpa o Enter pendente

            if (opcao == 0) {
                sobre();
                System.out.println("\nObrigado por escolher o Salão Bela Flor, sua beleza é nossa prioridade!");
                leia.close();
                System.exit(0);
            }

            switch (opcao) {
                case 1 -> System.out.println("\n[Funcionalidade de marcar horário]");
                case 2 -> System.out.println("\n[Lista de serviços: Corte, Manicure, Maquiagem...]");
                case 3 -> System.out.println("\n[Consulta de preços: Corte R$30, Manicure R$20...]");
                case 4 -> System.out.println("\n[Cancelamento de agendamento]");
                case 5 -> System.out.println("\n[Apagar Produto]");
                default -> System.out.println("\nOpção inválida!");
            }

            System.out.println("\nPressione Enter para continuar...");
            leia.nextLine(); // pausa
        }
    }

    // Método sobre
    public static void sobre() {
        System.out.println("\nSalão Bela Flor - sua beleza é nossa prioridade!");
        System.out.println("Desenvolvido por Thalita Lima\n");
    }
}
