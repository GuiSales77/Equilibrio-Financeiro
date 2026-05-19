import java.time.LocalDate;

public abstract class Transacao {
    private String id;
    private String descricao;
    private double valor;
    private LocalDate data;

    public Transacao(String id, String descricao, double valor, LocalDate data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    public String getId() { return id; }
    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }

    public abstract double calcularImpacto();

    @Override
    public String toString() {
        return "ID: " + id + ", Descrição: " + descricao + ", Valor: " + String.format("%.2f", valor) + ", Data: " + data;
    }
}
