import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = 0;
        int fatorial = 1;

        System.out.println("""
                FATORIAL
                Informe um numero:
                """);
        numero = entrada.nextInt();

        for (int i = 1; i <= numero; i++) {
            fatorial *= i;

        }

        System.out.println(String.format("O fatorial de %d é %d...", numero, fatorial));
    }
}
