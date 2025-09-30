package salao.model;

public class Manicure extends Servico {

    private boolean comAlongamento;

    public Manicure(int id, String nome, double preco, boolean comAlongamento) {
        super(id, nome, preco);
        this.comAlongamento = comAlongamento;
    }

    public boolean isComAlongamento() { return comAlongamento; }
    public void setComAlongamento(boolean comAlongamento) { this.comAlongamento = comAlongamento; }

    @Override
    public void exibirDetalhes() {
        String alongamento = comAlongamento ? "com alongamento" : "sem alongamento";
        System.out.println("Manicure: " + getNome() + " | " + alongamento + " | Preço: R$" + getPreco());
    }
}
