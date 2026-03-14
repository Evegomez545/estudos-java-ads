package conta_bancaria;

public class Banco {

    private int numConta;
    private String titular;
    private double saldo;
    private boolean ativa;



    public String detalhes() {

        return "=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=\n" +
                "Numero da conta: " + this.numConta + "\n" +
                "Nome do titular: " + this.titular + "\n" +
                "Saldo: " + this.saldo + "\n" +
                "Está ativa: " + this.ativa;
    }

    public void abrirConta() {
        if (this.getAtiva()) {
            this.saldo = 50.0;
            System.out.println("Conta aberta com sucesso!");
        }else {
            System.out.println("Não é possivel abrir conta. Está inátiva");
        }

    }


    public void depositar(){


    }

    public void sacar() {

    }

    private void exibirSaldo() {


    }

    public Banco(int numConta, String titular, double saldo, boolean ativa) {
        this.numConta = numConta;
        this.titular = titular;
        this.saldo = saldo;
        this.ativa = true;

    }

    private int getNumConta() {
        return numConta;
    }

    private void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    private String getTitular() {
        return titular;
    }

    private void setTitular(String titular) {
        this.titular = titular;
    }

    private double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    private boolean getAtiva() {
        return ativa;
    }

    private void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
}
