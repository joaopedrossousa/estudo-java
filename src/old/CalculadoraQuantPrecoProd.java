public class CalculadoraQuantPrecoProd {
    public static void main(String[] args){

        double precoProduto;
        int quantidade;

        precoProduto = 7.69;
        quantidade = 5;
        double total = precoProduto * quantidade;

        System.out.println("""
                Valor Unitário do Produto: R$%.2f
                Quantiadade: %d
                Total: R$%.2f
                """.formatted(precoProduto, quantidade, total));

    }
}
