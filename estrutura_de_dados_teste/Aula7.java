package estrutura_de_dados_teste;

import estrutura_de_dados.Vetor;

import java.sql.SQLOutput;

public class Aula7 {
    public static void main(String[] args) {

        Vetor vetor = new Vetor(10);

        vetor.adicionar("B ");
        vetor.adicionar("C ");
        vetor.adicionar("E ");
        vetor.adicionar("F ");
        vetor.adicionar("G ");
        System.out.println(vetor);

        vetor.adiciona(0, "A");
        System.out.println(vetor);

        vetor.adiciona(3, "D");
        System.out.println(vetor);


    }
}
