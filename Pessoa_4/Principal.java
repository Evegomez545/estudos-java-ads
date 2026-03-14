package Pessoa_4;

public class Principal {
    public static void main(String[] args) {

        Visitante v1 = new Visitante ();
        v1.setNome("Juliano");
        v1.setIdade(25);
        v1.setSexo("Masc");
        System.out.println("=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println(v1.toString());
        System.out.println("=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");

        Aluno a1 = new Aluno();
        a1.setNome("Eve");
        a1.setMatricula(1234);
        a1.setCurso ("Java");
        a1.setIdade(25);
        a1.setSexo("Fem");
        a1.pagarMensalidade();
        System.out.println(a1.toString());



        Bolsista b1 = new Bolsista();
        b1.setNome("Vinicius");
        b1.setMatricula(1222);
        b1.setBolsa(12.5f);
        b1.setCurso("ADS");
        b1.setIdade(18);
        b1.setSexo("Masc");
        System.out.println("=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        b1.pagarMensalidade();
        System.out.println(b1.toString());


        Professor p1 = new Professor();
        p1.setNome("Luiz");
        p1.setEspecialidade("Professor de TI");
        p1.setIdade(42);
        p1.setSexo("Masc");
        System.out.println("=-=-=-==-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        p1.receberAum();
        p1.setSalario(3000f);
        System.out.println(p1.toString());








    }
}
