import java.util.Scanner;

public class MenuCalcular {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcaoMenu = 0;

        System.out.println("""
                MENU CALCULADORA
                [1] Calcular Área do Quadrado
                [2] Calcular Área do Triangulo
                Selecione uma Opção:
                """);
        opcaoMenu = entrada.nextInt();

        if (opcaoMenu == 1){
            double ladoUm = 0;
            double ladoDois = 0;
            double area = 0;

            System.out.println("CALCULAR ÁREA NO QUADRADO: ");
            System.out.println("Informe o lado 1 [L1]: ");
            ladoUm = entrada.nextDouble();
            System.out.println("Informe o lado 2 [L2]:  ");
            ladoDois = entrada.nextDouble();
            area = ladoUm * ladoDois;
            System.out.println(String.format("A área do quadrado é: %.1fcm²", area));

        }
        if (opcaoMenu == 2){
            double base = 0;
            double altura = 0;
            double area = 0;
            System.out.println("CALCULAR ÁREA DO TRIANGULO: ");
            System.out.println("Informe a Base: ");
            base = entrada.nextDouble();
            System.out.println("Informe a Altura: ");
            altura = entrada.nextDouble();
            area = (base * altura) / 2;
            System.out.println(String.format("A área do triangulo é %.1fcm²",area));
        }
    }
}
