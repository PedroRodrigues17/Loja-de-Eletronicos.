

public class Main {
        public static void main (String[] args) {
            Loja minhaLoja = new Loja();

            minhaLoja.adicionarProduto(new Eletronico("Smart TV", 2500.0, 5, "Samsung"));
            minhaLoja.adicionarProduto(new Movel("Sofá ", 3290.0, 2, "Couro "));

            System.out.println("--- venda 1: Venda com sucesso ---");
            minhaLoja.realizarVenda("Smart TV", 2);

            System.out.println("\n--- segunda venda: Venda com estoque insuficiente ---");
            minhaLoja.realizarVenda("Smart TV", 5   );

            System.out.println("\n--- venda 3: Venda de produto inexistente ---");
            minhaLoja.realizarVenda("Geladeira", 1);
        }


}
