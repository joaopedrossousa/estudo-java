import java.util.Scanner;

public class LoopComWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int contNotas = 0;

        while(nota != -1) {
            System.out.println("Avalie o Filme ou -1 para encerrar: ");
            nota = input.nextDouble();
            if (nota >= 0) {
                mediaAvaliacao += nota;
                contNotas += 1;
            }

        }

        System.out.println(String.format("Média Avaliação: %.1f", mediaAvaliacao/contNotas));

    }
}
