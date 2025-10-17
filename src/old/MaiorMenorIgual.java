import java.util.Scanner;

public class MaiorMenorIgual {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int primeiroNumero = 0;
        int segundoNumero = 0;

        System.out.println("Informe o primeiro numero: ");
        primeiroNumero = entrada.nextInt();
        System.out.println("Informe o segundo numero: ");
        segundoNumero = entrada.nextInt();

        if (primeiroNumero == segundoNumero){
            System.out.println("Os numeros são iguais... ");
        }
        if (primeiroNumero > segundoNumero){
            System.out.println(String.format("O numero %d é maior que %d...(Primeiro é maior.)", primeiroNumero,segundoNumero));
        }else{
            System.out.println(String.format("O numero %d é maior que %d...(Segundo é maior).", segundoNumero, primeiroNumero));
        }

    }
}
