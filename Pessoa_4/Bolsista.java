package Pessoa_4;

import java.sql.SQLOutput;

public class Bolsista extends Aluno {

    private float bolsa;


    public void renovarBolsa() {
        System.out.println("Renovando bolsa de: " + this.getNome());

    }

    @Override
    public void pagarMensalidade() {
        System.out.println(this.getNome() + " é bolsista! Pagamento facilitado");

    }

    public float getBolsa() {
        return bolsa;
    }

    public void setBolsa(float bolsa) {
        this.bolsa = bolsa;
    }

    @Override
    public String toString() {
        return "Bolsista {" +
                "nome = '" + this.getNome() + '\'' +
                ", matricula = " + this.getMatricula() +
                ", curso = '" + this.getCurso() + '\'' +
                ", idade = " + this.getIdade() +
                ", sexo = '" + this.getSexo() + '\'' +
                ", bolsa = " + this.getBolsa() + "%" +
                '}';
    }
}
