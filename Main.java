import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();

        System.out.println("\n--- Bem-vindo ao Gerenciador Financeiro Pessoal! ---");
        gerenciador.carregarTransacoes("transacoes.txt");

        int opcao;
        do {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar Ganho");
            System.out.println("2. Adicionar Gasto");
            System.out.println("3. Ver Saldo Atual");
            System.out.println("4. Ver Relatório de Gastos por Categoria");
            System.out.println("5. Receber Conselhos Financeiros");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    adicionarGanho(scanner, gerenciador);
                    break;
                case 2:
                    adicionarGasto(scanner, gerenciador);
                    break;
                case 3:
                    System.out.printf("\nSaldo Atual: R$ %.2f\n", gerenciador.getSaldo());
                    break;
                case 4:
                    gerenciador.gerarRelatorioGastosPorCategoria();
                    break;
                case 5:
                    gerenciador.verificarSituacaoFinanceira();
                    break;
                case 0:
                    System.out.println("Saindo do programa. Suas transações serão salvas.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        gerenciador.salvarTransacoes("transacoes.txt");
        scanner.close();
        System.out.println("\n--- Obrigado por usar o Gerenciador Financeiro! ---");
    }

    private static void adicionarGanho(Scanner scanner, GerenciadorFinanceiro gerenciador) {
        System.out.println("\n--- Adicionar Ganho ---");
        System.out.print("Descrição do ganho: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor do ganho: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Consumir a quebra de linha
        System.out.print("Origem do ganho (ex: Salário, Freelance): ");
        String origem = scanner.nextLine();

        String id = UUID.randomUUID().toString();
        Ganho ganho = new Ganho(id, descricao, valor, LocalDate.now(), origem);
        gerenciador.adicionarTransacao(ganho);
        System.out.println("Ganho adicionado com sucesso!");
    }

    private static void adicionarGasto(Scanner scanner, GerenciadorFinanceiro gerenciador) {
        System.out.println("\n--- Adicionar Gasto ---");
        System.out.print("Descrição do gasto: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor do gasto: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Consumir a quebra de linha
        System.out.print("Categoria do gasto (ex: Alimentação, Transporte, Lazer): ");
        String categoria = scanner.nextLine();

        String id = UUID.randomUUID().toString();
        Gasto gasto = new Gasto(id, descricao, valor, LocalDate.now(), categoria);
        gerenciador.adicionarTransacao(gasto);
        System.out.println("Gasto adicionado com sucesso!");
    }
}
