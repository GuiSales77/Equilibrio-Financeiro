import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Transacao> transacoes;
    private double saldo;
    private MensagensConselho mensagensConselho;

    public GerenciadorFinanceiro() {
        this.transacoes = new ArrayList<>();
        this.saldo = 0.0;
        this.mensagensConselho = new MensagensConselho();
    }

    public void adicionarTransacao(Transacao transacao) {
        this.transacoes.add(transacao);
        this.saldo += transacao.calcularImpacto();
    }

    public double getSaldo() {
        return saldo;
    }

    public void gerarRelatorioGastosPorCategoria() {
        System.out.println("\n--- Relatório de Gastos por Categoria ---");
        transacoes.stream()
                .filter(t -> t instanceof Gasto)
                .collect(Collectors.groupingBy(t -> ((Gasto) t).getCategoria(),
                        Collectors.summingDouble(Transacao::getValor)))
                .forEach((categoria, total) -> System.out.printf("%-20s: R$ %.2f\n", categoria, total));
        System.out.println("----------------------------------------");
    }

    public void verificarSituacaoFinanceira() {
        System.out.println("\n--- Conselhos Financeiros ---");
        if (saldo < 0) {
            System.out.println("Seu saldo está negativo! " + mensagensConselho.getMensagemAltoGasto());
        } else if (saldo > 1000 && calcularTotalGastosUltimoMes() < 500) {
            System.out.println("Parabéns! " + mensagensConselho.getMensagemEconomia());
        } else {
            System.out.println("Continue monitorando seus gastos e ganhos para manter o controle!");
        }
        System.out.println("-----------------------------");
    }

    private double calcularTotalGastosUltimoMes() {
        LocalDate umMesAtras = LocalDate.now().minusMonths(1);
        return transacoes.stream()
                .filter(t -> t instanceof Gasto && t.getData().isAfter(umMesAtras))
                .mapToDouble(Transacao::getValor)
                .sum();
    }

    public void salvarTransacoes(String nomeArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Transacao t : transacoes) {
                if (t instanceof Gasto) {
                    Gasto g = (Gasto) t;
                    writer.write(String.format("GASTO,%s,%s,%.2f,%s,%s\n",
                            g.getId(), g.getDescricao(), g.getValor(), g.getData(), g.getCategoria()));
                } else if (t instanceof Ganho) {
                    Ganho gn = (Ganho) t;
                    writer.write(String.format("GANHO,%s,%s,%.2f,%s,%s\n",
                            gn.getId(), gn.getDescricao(), gn.getValor(), gn.getData(), gn.getOrigem()));
                }
            }
            System.out.println("Transações salvas com sucesso em " + nomeArquivo);
        } catch (IOException e) {
            System.err.println("Erro ao salvar transações: " + e.getMessage());
        }
    }

    public void carregarTransacoes(String nomeArquivo) {
        transacoes.clear();
        saldo = 0.0;
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 6) {
                    String tipo = partes[0];
                    String id = partes[1];
                    String descricao = partes[2];
                    double valor = Double.parseDouble(partes[3]);
                    LocalDate data = LocalDate.parse(partes[4]);
                    String extra = partes[5];

                    if ("GASTO".equals(tipo)) {
                        adicionarTransacao(new Gasto(id, descricao, valor, data, extra));
                    } else if ("GANHO".equals(tipo)) {
                        adicionarTransacao(new Ganho(id, descricao, valor, data, extra));
                    }
                }
            }
            System.out.println("Transações carregadas com sucesso de " + nomeArquivo);
        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro ao carregar transações: " + e.getMessage());
        }
    }
}
