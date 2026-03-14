package Pessoa;

public class Professor extends Pessoa{

    private String especialidade;
    private float salário;

    public void receberAum(float aum) {
        this.salário += aum;

    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public float getSalário() {
        return salário;
    }

    public void setSalário(float salário) {
        this.salário = salário;
    }
}
