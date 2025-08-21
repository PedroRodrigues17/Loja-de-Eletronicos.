public class Movel extends Produto {
    private String material;

    public Movel(String nome, double preco, int quantidadeEmEstoque, String material) {
        super(nome, preco, quantidadeEmEstoque);
        this.material = material;
    }
}
