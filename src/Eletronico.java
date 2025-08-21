public class Eletronico extends Produto {
    private String marca;

    public Eletronico(String nome, double preco, int quantidadeEmEstoque, String marca) {
        super(nome, preco, quantidadeEmEstoque);
        this.marca = marca;
    }
}


