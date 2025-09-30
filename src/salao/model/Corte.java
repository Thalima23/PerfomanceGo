package salao.model;

public class Corte extends Servico {

    private String tipo;

    public Corte(int id, String nome, double preco, String tipo) {
        super(id, nome, preco);
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    @Override
    public void exibirDetalhes() {
        System.out.println("Corte: " + getNome() + " | Tipo: " + tipo + " | Preço: R$" + getPreco());
    }
}
