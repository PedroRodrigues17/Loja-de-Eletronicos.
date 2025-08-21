import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Produto> produtosDisponiveis;

    public Loja() {
        this.produtosDisponiveis = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        this.produtosDisponiveis.add(produto);
    }

    public void realizarVenda(String nomeProduto, int quantidade) {
        try {
            Produto produtoEncontrado = null;
            for (Produto produto : produtosDisponiveis) {
                if (produto.getNome().equals(nomeProduto)) {
                    produtoEncontrado = produto;
                    break;
                }
            }

            if (produtoEncontrado == null) {

                throw new Exception("ERRO: Produto '" + nomeProduto + "' não cadastrado.");
            }

            produtoEncontrado.darBaixaNoEstoque(quantidade);

            System.out.println("Venda de " + quantidade + " unidades do produto '" + nomeProduto + "' realizada com sucesso.");

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {

            System.err.println(e.getMessage());
        }
    }
}