public class Carro {
    String modelo;
    int ano = 0;
    String cor;

    void exibirFichaCarro(){
        System.out.println("""
                Modelo: %s
                Ano: %d
                Cor: %s                
                """.formatted(modelo, ano, cor));

    }


}
