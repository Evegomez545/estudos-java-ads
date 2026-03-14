package Animal;

public class Mamifero extends Animal {

    private String corPelo;


    @Override
    public void locomover() {
        System.out.println("Correndo");

    }

    @Override
    public void alimentar() {
        System.out.println("Mamando");

    }

    @Override
    public void emitirSom() {
        System.out.println("Som de mamídero");

    }

    public String getCorPelo() {
        return corPelo;
    }

    public void setCorPelo(String corPelo) {
        this.corPelo = corPelo;
    }

    @Override
    public String toString() {
        return "Mamifero {" +
                "nome = '" + nome + '\'' +
                ", corPelo = '" + corPelo + '\'' +
                ", peso = " + peso +
                ", idade = " + idade +
                ", membros = " + membros +
                '}';
    }
}
