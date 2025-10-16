public class CalculadoraDesconto {
    public static void main(String[] args){
        double precoOriginal = 12.66;
        double percentualDesconto = 10;
        double precoDesconto = precoOriginal - (precoOriginal * (percentualDesconto / 100));

        System.out.println("""
                Valor Original: %.2f
                Percentual de Desconto: %.2f
                Valor com Desconto: %.2f
                
                """.formatted(precoOriginal,percentualDesconto,precoDesconto));

    }
}
