package Animal;

public class Cachorro extends Mamifero {



    public void reagir(String frase) {
        if (frase.equals("Toma comida") || frase.equals("Olá")) {
            System.out.println("Abanar e Latir");
        } else {
            System.out.println("Rosnar");
        }
    }

    public void reagir(boolean dono) {
        if (dono) {
            System.out.println("Feliz em ver o dono");
        } else {
            System.out.println("Latir");
        }
    }


    public void abanarRabo() {
        System.out.println("Abanando rabo");
    }

    public void enterrarOsso() {
        System.out.println("Enterrando osso");
    }

    @Override
    public void locomover() {
        System.out.println("Correndo");
    }
    @Override
    public void alimentar(){
        System.out.println("Comendo ração");
    }

    @Override
    public void emitirSom() {
        System.out.println("Latindo");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }



}
