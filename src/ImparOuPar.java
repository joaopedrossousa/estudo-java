import java.util.Scanner;

public class ImparOuPar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = 0;
        System.out.println("""
                IMPAR OU PAR
                Informe um numero:
                """);
        numero = entrada.nextInt();

        if (numero % 2 == 0){
            System.out.println(String.format("O numero %d é par...", numero));
        }else{
            System.out.println(String.format("O numero %d é impar...", numero));
        }
    }
}
