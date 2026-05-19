public class Gasto extends Transacao {
    private String categoria;

    public Gasto(String id, String descricao, double valor, java.time.LocalDate data, String categoria) {
        super(id, descricao, valor, data);
        this.categoria = categoria;
    }

    public String getCategoria() { return categoria; }

    @Override
    public double calcularImpacto() {
        return -getValor();
    }

    @Override
    public String toString() {
        return super.toString() + ", Categoria: " + categoria + " (Gasto)";
    }
}
