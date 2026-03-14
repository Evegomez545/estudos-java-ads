package projeto_livro;

public class Projeto {
    public static void main(String[] args) {

        //  DECLARAR NOME E TAMANHO DO VETOR
        Pessoa[] p = new Pessoa[2];
        Livro[] l = new Livro[3];

        // CARACTERISTICA PESSOA
        p[0] =  new Pessoa("Pedro" , 22 , "Masc");
        p[1] = new Pessoa("Maria" , 25 , "Fem");

        // CARACTERISTICAS LIVRO
        l[0] = new Livro ("Apredendo Java", "Jose da Silva" , 300, 0 , false, p[0]);
        l[1] = new Livro ("POO para iniciantes" , "Pedro Paulo" , 500, 0 , false , p[0]);
        l[2] = new Livro ("Java Avançado", "Maria Candido" , 800 , 0 , false , p[0]);


        // CHAMAR EXECUÇÕES
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        l[0].abrir();
        l[0].folhear(200);
        l[0].avancarPag();
        System.out.println(l[0].detalhes());

        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println(l[1].detalhes());

    }
}
