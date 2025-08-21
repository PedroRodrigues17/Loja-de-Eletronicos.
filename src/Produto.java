public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque){
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }


    public void darBaixaNoEstoque (int quantidade){
        if(this.quantidadeEmEstoque < quantidade){
            throw new IllegalArgumentException("ERRO: Quantidade em estoque insuficiente para conclusao da venda");
        }
        this.quantidadeEmEstoque = this.quantidadeEmEstoque - quantidade;
    }
    public String getNome(){
        return nome;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }
}
