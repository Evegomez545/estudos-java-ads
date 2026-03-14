package estrutura_de_dados_teste;

import estrutura_de_dados.VetorObject;

public class Aula10 {

    public static void main(String[] args) {

        VetorObject vetor = new VetorObject(3);

        Contato c1 = new Contato ("Contato1", "123470746" , "contato1@gmail.com");
        Contato c2 = new Contato ("Contato2", "567880746" , "contato2@gmail.com");
        Contato c3 = new Contato ("Contato3", "910110746" , "contato3@gmail.com");

        Contato c4 = new Contato ("Contato1", "123470746" , "contato1@gmail.com");

        vetor.adicionar(c1);
        vetor.adicionar(c2);
        vetor.adicionar(c3);

        int pos = vetor.busca(c4);
        if ( pos > -1 ){
            System.out.println("Elemento existe no vetor");
        } else {
            System.out.println("Elemento não existe no vetor");
        }




        System.out.println("Tamanho = " + vetor.tamanho());


        System.out.println(vetor);


    }
}
