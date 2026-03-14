package assistir_video;

public class Principal {

    public static void main(String[] args) {

        Video v [] = new Video [3];
        v[0] = new Video ("Aula 1 de POO");
        v[1] = new Video ("Aula 12 de PHP");
        v[2] = new Video("Aula 10 de HTML");


        Gafanhoto g[] = new Gafanhoto[2];
        g[0] = new Gafanhoto("JUBILEU" , 25, "Fem", "Juba");
        g[1] = new Gafanhoto("CREUZA", 26 , "Fem", "Creu");



        Vizualizacao vis [] = new Vizualizacao[5];
        vis[0] = new Vizualizacao(g[0] , v[2]);
        v[2].play();
        System.out.println(vis [0].toString());

        vis [1] = new Vizualizacao(g[1] , v[1]);
        v[1].play();
        System.out.println(vis[1].toString());




    }
}
