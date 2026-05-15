import java.util.ArrayList;

public class Estoque {

    private ArrayList<Produto> produtos;

    public Estoque() {
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos() {

    }

    public Produto buscarProduto(String nome) {
        return null;
    }

    public Produto encontrarProdutoMaisCaro() {
        return null;
    }
}
