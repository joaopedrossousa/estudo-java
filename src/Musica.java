public class Musica {
    String artista;
    int anoLancamento;
    double avaliacao = 0;
    int numAvaliacoes = 0;

    void avalie(double nota){
        avaliacao += nota;
        numAvaliacoes += 1;
    }
    void fichaArtista(){
        System.out.println("""
                Artista: %s
                Ano de Lançamento: %d
                """.formatted(artista, anoLancamento));
    }

    void fichaAvaliacao(){
        System.out.println("""
                Foram Cadastradas %d Avaliações
                A média do Artista é: %.1f
                """.formatted(numAvaliacoes, avaliacao / numAvaliacoes));
    }
}
