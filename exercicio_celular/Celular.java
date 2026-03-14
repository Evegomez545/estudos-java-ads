package exercicio_celular;

public class Celular implements Eletronico {


    public String modelo;
    public int bateria;



    public void ligar() {
        if ( this.bateria > 0){
            System.out.println("O celular " + this.modelo + " está ligado..");
        } else {
            System.out.println("Impossível ligar");
        }

    }

    public void desligar() {
        if ( this.bateria <= 0) {
            System.out.println("O celular " + this.modelo + " Está desligando");
        } else {
            System.out.println("Ligado ✅");
        }


    }
    public int pegarNivelBateria() {
        return this.bateria;

    }

    @Override
    public void iniciarSistema() {
        if (this.bateria > 0) {
            System.out.println("Android/iOS iniciando... Bem-vindo!");
        }
    }

    @Override
    public void atualizarSoftware() {
        System.out.println("Buscando atualizações para o modelo " + this.modelo);
    }

    @Override
    public void exibirStatus() {
        System.out.println("Modelo: " + this.modelo + " | Bateria: " + this.bateria + "%");
    }
}
