package estrutura_de_dados_teste;

import estrutura_de_dados.Vetor;

public class Aula6 {
    public static void main(String[] args) {

        Vetor vetor = new Vetor(10);

        vetor.adicionar("elemento1");
        vetor.adicionar("elemento2");
        vetor.adicionar("elemento3");
        System.out.println(vetor.busca("elemento1"));

    }
}
