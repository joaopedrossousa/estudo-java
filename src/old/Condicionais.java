public class Condicionais {
    public static void main(String[] args) {
        int anoDeLançamento = 2000;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLançamento >= 2025) {
            System.out.println("Lançamento que os clientes estão curtindo!");
        } else {
            System.out.println("Filme antigo que vale a pena assistir!");
        }

        if (incluidoNoPlano && tipoPlano.equals("plus")){
            System.out.println("Filme liberado para assistir...");
        }else{
            System.out.println("Deseja alugar o filme?");
        }

    }
}
