package Pessoa;

public class Principal {
    public static void main(String[] args) {
       Pessoa p1 = new Pessoa();
       Aluno p2 = new Aluno();
       Professor p3 = new Professor();
       Funcionario p4 = new Funcionario();

       p1.setNome("Pedro");
       p2.setNome("Maria");
       p3.setNome("Claudio");
       p4.setNome("Fabiana");

       p1.setIdade(21);
       p2.setIdade(25);
       p3.setIdade(30);
       p4.setIdade(35);

       p2.setCurso("Informática");
       p3.setSalário(2500.75f);
       p4.setSetor("Estoque");

       p3.receberAum(500f);
       p4.mudarTrabalho();
       p2.cancelarMatri();


       p1.setSexo("Masc");
       p2.setSexo("Fem");
       p3.setSexo("Masc");
       p4.setSexo("Fem");

        System.out.println(p1.detalhes());
        System.out.println(p2.detalhes());
        System.out.println(p3.detalhes());
        System.out.println(p4.detalhes());



    }
}
