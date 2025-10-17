import java.util.Scanner;

public class ProgramaPrincipal {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        /*---------------------------------------------------------------*/
        //Ex1

        Pessoa primeiroUsuario = new Pessoa();
        primeiroUsuario.nomePessoa = "João Pedro";
        primeiroUsuario.comprimenta();

        /*------------------------------------------------------------- */
        Calculadora calcular = new Calculadora();
        System.out.println("Informe um numero inteiro: ");
        int numeroInformado = 0;
        numeroInformado = entrada.nextInt();
        calcular.numero = numeroInformado;
        System.out.println("O dobro de %d é %d...".formatted(numeroInformado,calcular.calcularDobro()));







    }
}