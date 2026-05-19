import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MensagensConselho {
    private List<String> mensagensAltoGasto;
    private List<String> mensagensEconomia;
    private Random random;

    public MensagensConselho() {
        mensagensAltoGasto = Arrays.asList(
                "Cuidado com os gastos! Seu orçamento pode estar apertado. Que tal revisar suas despesas da semana?",
                "Revise suas despesas, alguns gastos estão acima do esperado. Pequenas mudanças fazem grande diferença!",
                "Pense duas vezes antes de gastar, seu dinheiro pode ser melhor aproveitado em outras áreas.",
                "Seus gastos recentes indicam uma tendência de alta. Considere criar um orçamento para o próximo mês."
        );
        mensagensEconomia = Arrays.asList(
                "Parabéns! Você está no caminho certo para uma vida financeira saudável. Continue assim!",
                "Excelente trabalho! Continue economizando e vendo seu dinheiro crescer. Seu futuro agradece!",
                "Seus hábitos financeiros são admiráveis! Mantenha o bom trabalho e inspire outros.",
                "Impressionante! Sua disciplina financeira está rendendo frutos. Que tal definir uma nova meta de economia?"
        );
        random = new Random();
    }

    public String getMensagemAltoGasto() {
        return mensagensAltoGasto.get(random.nextInt(mensagensAltoGasto.size()));
    }

    public String getMensagemEconomia() {
        return mensagensEconomia.get(random.nextInt(mensagensEconomia.size()));
    }
}
