public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        Produto p1 = new Produto("Mouse", 80.0);
        Produto p2 = new Produto("Teclado", 150.0);
        Produto p3 = new Produto("Monitor", 300.0);
        Produto p4 = new Produto("Cadeira", 500.0);

        estoque.adicionarProduto(p1);
        estoque.adicionarProduto(p2);

        System.out.println("Produtos adicionados com sucesso!");
        System.out.println(p3 + " " + p4);

        Produto encontrado = estoque.buscarProduto("Mouse");

        if (encontrado != null) {
            System.out.println("Produto encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
}