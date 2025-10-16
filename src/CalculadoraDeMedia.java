public class CalculadoraDeMedia {
    public static void main(String[] args){
        double nota1 = 6.5;
        double nota2 = 8.2;
        double media = (nota1 + nota2) / 2;
        System.out.println(String.format("A media entra a N1: %.2f e a N2: %.2f é %.2f", nota1, nota2, media));
    }
}
