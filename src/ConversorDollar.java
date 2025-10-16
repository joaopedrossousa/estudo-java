public class ConversorDollar {
    public static void main(String[] args){
        double valorEmDolares = 150.68;
        double cotacaoDolar = 5.46;
        double conversaoReal = valorEmDolares * cotacaoDolar;

        System.out.println("""
                Valor em Dolar: $%.2f
                Cotação atual Dolar para Real: 1$ == %.2f
                Conversão Dolar para Real: %.2f 
                """.formatted(valorEmDolares,cotacaoDolar, conversaoReal));
    }
}
