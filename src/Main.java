public class Main {
    public static void main(String[] args){
        System.out.println("Esse é o ScreenMatch");
        System.out.println("Filme: Top Gun Maverick");
        String anoDeLancamento;
        anoDeLancamento = "2022";
        System.out.println("Ano de Lançamento: " + anoDeLancamento);
        if (anoDeLancamento.equals("2022")){
            System.out.println("O filme foi lançado a tres anos atras...");
        }
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        System.out.println("Nota do Filme: " + notaDoFilme);
        //Média calculada pelas 3 notas dos usuarios. Teste de comentário
        /*
        Outro teste de comentário
         */
        double mediaFilme = (9.8 + 6.3 + 8.0) / 3;
        System.out.println("Media de Notas do Filme: " + mediaFilme);

        //Conversão de tipo (casting)
        int classificaoFilme = (int) (mediaFilme/2);
        //classificaoFilme = (int) (mediaFilme/2);
        System.out.println("Estrelas do Filme: " + classificaoFilme);



        if (mediaFilme >= 8){
            System.out.println("Classificação do filme: Alta");
        }
        String sinopseFilme;
        String personagemFilme = "Pete Maverick Mitchell";
        sinopseFilme = """
                Depois de mais de 30 anos de serviço como um dos principais aviadores da Marinha, 
                %s está de volta, rompendo os limites como um piloto de testes corajoso. 
                No mundo contemporâneo das guerras tecnológicas, Maverick enfrenta drones e prova que o 
                fator humano ainda é essencial.
                Ano de Lançamento: """.formatted(personagemFilme) +anoDeLancamento;
        System.out.println(sinopseFilme);

        String atorPrincipal;
        atorPrincipal = "Tom Cruise";
        System.out.println(String.format("Ator principal: %s", atorPrincipal));


        if (incluidoNoPlano){
            System.out.println("O filme está incluido no seu plano...");
        }


    }
}
