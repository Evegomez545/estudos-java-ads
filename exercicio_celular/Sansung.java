package exercicio_celular;

public class Sansung implements Eletronico {


    public String modelo;
    public int bateria;


    @Override
    public void iniciarSistema() {
        System.out.println("Galaxy carregando... Android iniciado!");

    }

    @Override
    public void atualizarSoftware() {

    }

    @Override
    public void exibirStatus() {
        if (this.bateria > 100) {
            System.out.println("Erro: Bateria superaquecida! ");
        } else {
            System.out.println("Samsung: Super carga em 50%");
        }


    }
}
