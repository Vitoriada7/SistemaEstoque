public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        Produto p1 = new Produto("Mouse", 80.0);
        Produto p2 = new Produto("Teclado", 150.0);

        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);

        System.out.println("Produtos adicionados com sucesso!");

        estoque.listarProdutos();
    }
}