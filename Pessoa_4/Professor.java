package Pessoa_4;

public class Professor extends Pessoa{

    private String especialidade;
    private float salario;

    public void receberAum() {
        System.out.println(this.getNome() + " vai receber uma aumento ");
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public float getSalario(float v) {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Professor {" +
                "nome = '" + this.getNome() + '\'' +
                ", idade = " + this.getIdade() +
                ", sexo = '" + this.getSexo() + '\'' +
                ", especialidade = '" + this.especialidade + '\'' +
                ", salario = R$" + this.salario +
                '}';
    }
}
