import java.util.Scanner;

public class PositivoOuNegativo {
    public static void main(String[] args) {
        String continuar = "s";
        Scanner entrada = new Scanner(System.in);
        int numero = 0;

        while (continuar.equals("s")){
            System.out.println("Informe um numero: ");
            numero = entrada.nextInt();

            if(numero >= 0){
                System.out.println("O número que voce digitou é positivo! ");
            }else{
                System.out.println("O número que voce digitou é negativo!");
            }
            System.out.println("Deseja continuar?[s] para SIM, [n] para NÃO...");
            continuar = entrada.next();
            if (!continuar.equals("s")){
                System.out.println("Programa encerado...");
                break;
            }

        }
    }
}
