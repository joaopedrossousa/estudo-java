import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        int numAleatorio = new Random().nextInt(11);
        boolean acerto = false;
        int contTentativas = 1;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Um numero aleatório entre 0 e 100 foi gerado, tente acertar...");

        while(acerto == false && contTentativas < 6){
            System.out.println("Tentativa [" +contTentativas + "]: ");
            int tentativa = entrada.nextInt();
            contTentativas ++;

            if (tentativa == numAleatorio){
                acerto = true;
                System.out.println("Parabéns voce acertou!!!");
            }else{
                if (contTentativas < 6) {
                    System.out.println("Voce errou, tente novamente...");
                }
            }

        }
        if (acerto == false) {
            System.out.println("""
                    Voce excedeu o limite de tentativas....
                    O numero aleatório era %d
                    """.formatted(numAleatorio));
        }
    }
}
