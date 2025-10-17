import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = 0;
        System.out.println("""
                TABUADA
                Informe um numero: 
                """);
        numero = entrada.nextInt();

        for (int i = 1; i < 11; i++) {
            System.out.println(String.format("%d X %d = %d",numero, i, numero * i));

        }
    }
}
