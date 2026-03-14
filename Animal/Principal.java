package Animal;

public class Principal {
    public static void main(String[] args) {

        Mamifero m = new Mamifero();
        Reptil r = new Reptil();
        Peixe p = new Peixe();
        Ave a  = new Ave ();

        Canguru c = new Canguru();
        Cachorro k = new Cachorro();

        m.setPeso(85.3f);
        m.setIdade(2);
        m.setMembros(4);
        m.setCorPelo("Marrom");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        m.locomover();
        m.alimentar();
        m.emitirSom();
        System.out.println(m.toString());


        c.setPeso(55.3f);
        c.setIdade(3);
        c.setMembros(4);
        c.setCorPelo("Preto e branco");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        c.locomover();
        c.alimentar();
        c.emitirSom();
        System.out.println(c.toString());


        k.setNome("CACHORRO");
        k.setPeso(3.94f);
        k.setIdade(5);
        k.setMembros(4);
        k.setCorPelo("Caramelo");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        k.locomover();
        k.alimentar();
        k.emitirSom();
        k.enterrarOsso();
        k.reagir("Toma agua");
        k.reagir(true);
        System.out.println(k.toString());







    }
}
