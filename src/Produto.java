public class Produto {
    String nome;
    double preco;
    int quantidade;

    public double CalcularValorTotal() {
        return preco * quantidade;
    }
    public void exibirProduto() {
        System.out.println("Nome do produto: " + nome);
        System.out.println("preço  do produto: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("valor total em estoque:R$ " + CalcularValorTotal());

    }
}
