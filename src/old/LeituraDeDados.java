import java.util.Scanner;

public class LeituraDeDados {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu filme favorito: ");
        String filme = leitura.nextLine();
        System.out.println("Qual o ano de lançamento? ");
        int anoLancamento = leitura.nextInt();
        System.out.println("Avalie o Filme: ");
        double avaliacao = leitura.nextDouble();

        System.out.println("""
                Filme Informado: %s
                Ano de Lançamento: %d
                Avaliação: %.2f
                """.formatted(filme,anoLancamento,avaliacao));
    }
}
