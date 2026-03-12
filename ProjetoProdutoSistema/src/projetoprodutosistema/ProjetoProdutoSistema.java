package projetoprodutosistema;

public class ProjetoProdutoSistema{

    public static void main(String[] args) {

        ProdutoEletronico eletronico = new ProdutoEletronico();
        eletronico.setNome("Notebook");
        eletronico.setPreco(3500.00);
        eletronico.setVoltagem(220);

        ProdutoAlimenticio alimento = new ProdutoAlimenticio();
        alimento.setNome("Chocolate");
        alimento.setPreco(8.50);
        alimento.setDataValidade("10/12/2026");

        System.out.println("Produto Eletronico");
        System.out.println("Nome: " + eletronico.getNome());
        System.out.println("Preco: " + eletronico.getPreco());
        System.out.println("Voltagem: " + eletronico.getVoltagem());

        System.out.println();

        System.out.println("Produto Alimenticio");
        System.out.println("Nome: " + alimento.getNome());
        System.out.println("Preco: " + alimento.getPreco());
        System.out.println("Data de Validade: " + alimento.getDataValidade());
    }
}