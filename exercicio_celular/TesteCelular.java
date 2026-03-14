package exercicio_celular;

public class TesteCelular {

    public static void main(String[] args) {

        Celular tel1 = new Celular();

        tel1.modelo = "iPhone 15";
        tel1.bateria = 100;


        // 2. Criando o segundo celular (Samsung)
        Sansung tel2 = new Sansung();
        tel2.modelo = "Galaxy S24";
        tel2.bateria = 150;

        // --- Exibindo o primeiro celular ---
        System.out.println("--- DADOS DO CELULAR 1 ---");
        tel1.iniciarSistema();
        tel1.exibirStatus();
        tel1.ligar();

        System.out.println();

        System.out.println("--- DADOS DO CELULAR 2 ---");
        tel2.iniciarSistema();
        tel2.exibirStatus();

        int cargaSansung = tel2.bateria;
        if (cargaSansung == 100) {
            System.out.println("O Sansung também está com carga total!");
        }


        int carga = tel1.bateria;

        if (carga == 100) {
            System.out.println("A bateria está em " + tel1.bateria + "%  Bateria cheia");
        }else if (carga == 20) {
            System.out.println("Bateria fraca");
        } else{
            System.out.println("Bateria em uso");
        }

    }



}
