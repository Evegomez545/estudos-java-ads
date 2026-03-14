package conta_bancaria;

public class ContaBancaria {
    public static void main(String[] args) {

        Cliente c1 = new Cliente ("Evelyn", "148.143.797 - 65");
        Cliente c2 = new Cliente ("Irys", "148.143.797 - 65");

        Banco b1 = new Banco (1001, c1.getNome(), 0.0, true);
        Banco b2 = new Banco(1002, c2.getNome(), 0.0, true);

        b1.abrirConta();
        System.out.println(b1.detalhes());
        System.out.println(b2.detalhes());









    }
}
