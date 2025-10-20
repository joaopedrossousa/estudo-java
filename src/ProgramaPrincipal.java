import java.util.Scanner;

public class ProgramaPrincipal {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        /*---------------------------------------------------------------*/
        //Ex1

        Pessoa primeiroUsuario = new Pessoa();
        primeiroUsuario.nomePessoa = "João Pedro";
        primeiroUsuario.comprimenta();

        /*
        //Ex2

        Calculadora calcular = new Calculadora();
        System.out.println("Informe um numero inteiro: ");
        int numeroInformado = 0;
        numeroInformado = entrada.nextInt();
        calcular.numero = numeroInformado;
        System.out.println("O dobro de %d é %d...".formatted(numeroInformado,calcular.calcularDobro()));
        */
        /*
        //Ex3
        Musica cadArtista = new Musica();
        cadArtista.artista = "Michael Jackson";
        cadArtista.anoLancamento = 1987;
        cadArtista.fichaArtista();

        while(true){
            System.out.println("Dê uma nota ao artista: ");
            double notaInformada = entrada.nextDouble();
            entrada.nextLine();
            cadArtista.avalie(notaInformada);
            System.out.println("Deseja avaliar novamente? [s] para SIM [n] para NÃO:");
            String continuar = entrada.nextLine();
            if (continuar.equals("n")){
                break;
            }

        }

        cadArtista.fichaAvaliacao();

    }
         */

    Carro cadastroVeiculo = new Carro();

        System.out.println("Informe o Modelo do Carro: ");
        cadastroVeiculo.modelo = entrada.nextLine();
        System.out.println("Informe o Ano do Carro: ");
        cadastroVeiculo.ano = entrada.nextInt();
        System.out.println("Informe a Cor do Carro:");
        //Limpando o Buffer
        entrada.nextLine();
        cadastroVeiculo.cor = entrada.nextLine();
        System.out.println("VEICULO CADASTRADO: ");
        cadastroVeiculo.exibirFichaCarro();

    }
}