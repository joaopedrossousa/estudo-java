import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Avalie o Filme: ");
            nota = input.nextDouble();
            mediaAvaliacao += nota;

        }

        System.out.println(String.format("Média Avaliação: %.1f", mediaAvaliacao/3));
    }
}
