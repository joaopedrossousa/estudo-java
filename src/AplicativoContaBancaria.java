import java.util.Scanner;

public class AplicativoContaBancaria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcoesMenu = 0;
        String nomeUsuario = "João Pedro Silva Sousa";
        String tipoConta = "Conta Corrente";
        double saldoConta = 0;
        System.out.println("""
                    *****************************
                    DADOS DA CONTA BANCARIA
                    
                    NOME: %s
                    TIPO DE CONTA: %s
                    SALDO ATUAL: R$%.2f
                    
                    *****************************
                    """.formatted(nomeUsuario, tipoConta, saldoConta));

        while(true) {
            double valorDeposito = 0;
            double valorSaque = 0;

            System.out.println("""
                    OPERAÇÕES
                    
                    [1] CONSULTAR SALDO
                    [2] DEPOSITAR
                    [3] SACAR
                    [4] SAIR
                    
                    SELECIONE UMA OPÇÃO:
                    
                    """);


            opcoesMenu = entrada.nextInt();

            if(opcoesMenu == 1){
                System.out.println("""
                        SALDO ATUAL: R$%.2f
                        """.formatted(saldoConta));
            }else if (opcoesMenu == 2){
                System.out.println("QUAL VALOR DESEJA DEPOSITAR? ");
                valorDeposito = entrada.nextDouble();
                saldoConta += valorDeposito;
                System.out.println("DEPOSITO REALIZADO COM SUCESSO...");
                System.out.println("NOVO SALDO: R$%.2f".formatted(saldoConta));
            }else if (opcoesMenu == 3){
                System.out.println("QUAL VALOR DESEJA SACAR? ");
                valorSaque = entrada.nextDouble();
                if(valorSaque > saldoConta){
                    System.out.println("SALDO INSUFICIENTE...");
                }else {
                    saldoConta -= valorSaque;
                    System.out.println("SAQUE REALIZADO COM SUCESSO...");
                    System.out.println("NOVO SALDO: R$%.2f".formatted(saldoConta));
                }
            }else if(opcoesMenu == 4){
                System.out.println("SERVIÇO ENCERRADO...");
                break;
            }else{
                System.out.println("OPÇÃO INVALIDA...");
            }
        }
    }
}
