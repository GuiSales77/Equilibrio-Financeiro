public class Ganho extends Transacao {
    private String origem;

    public Ganho(String id, String descricao, double valor, java.time.LocalDate data, String origem) {
        super(id, descricao, valor, data);
        this.origem = origem;
    }

    public String getOrigem() { return origem; }

    @Override
    public double calcularImpacto() {
        return getValor();
    }

    @Override
    public String toString() {
        return super.toString() + ", Origem: " + origem + " (Ganho)";
    }
}
