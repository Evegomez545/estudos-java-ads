/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula05;

public class Banco {

    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoAtual() {
        System.out.println("---------------------------");
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
    }

    //METODO
    public void abrirConta(String t) {
        this.setTipo(t);
        this.setStatus(true);

        if (t.equals("Corrente")) {
            this.saldo = (50);

        } else if (t.equals("Poupanca")) {
            this.setSaldo(150);

        }
        System.out.println("Conta aberta com sucesso!");

    }

    public void fecharConta() {
        if (this.getSaldo() > 0) {
            System.out.println("Conta com dinheiro");
        } else if (this.getSaldo() < 0) {
            System.out.println("Conta em debito");
        } else {
            this.setStatus(false);
            System.out.println("Conta fechada com sucesso!");
        }

    }

    public void depositar(float v) {
        if (this.getStatus()) {
            // this.saldo = this.saldo + v;
            this.setSaldo(this.getSaldo() + v);
            System.out.println("Deposito realizado com sucesso na conta de " + this.getDono());

        } else {
            System.out.println("Impossível depositar em uma conta fechada!");
        }

    }

    public void sacar(float v) {
        if (this.getStatus()) {
            if (this.getSaldo() >= v) {
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Saque de R$" + v + " realizado com sucesso");

            } else {
                System.out.println("Saldo insuficiente para saque.");

            }
        } else {
            System.out.println("Impossível sacar de uma conta fechada!");
        }

    }

    public void emprestimo(float v) {
        if (this.getStatus() && this.getTipo().equals("Corrente")) {
            this.setSaldo(this.getSaldo() + v);
            System.out.println("Empréstimo de R$" + v + " concedido para " + this.getDono());
            System.out.println("Lembre-se: você agora deve este valor ao banco!");

        } else {
            System.out.println("Empréstimo negado! Verifique o status ou o tipo da conta.");
        }

    }

    public void pagarMensal() {
        int v = 0;
        if (this.getTipo().equals("Corrente")) {
            v = 12;

        } else if (this.getTipo().equals("Poupanca")) {
            v = 20;
        }

        if (this.getStatus()) {
            if (this.getSaldo() >= v) {
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Mensalidade de R$" + v + " paga com sucesso.");
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("Impossível pagar: conta fechada!");
        }

        //metodos especiais
    }

   public Banco() {
        this.setSaldo(0);
        this.setStatus(false);
    }

    public void setNumConta(int n) {
        this.numConta = n;
    }

    public int getNumConta() {
        return this.numConta;
    }

    public void setTipo(String t) {
        this.tipo = t;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setDono(String d) {
        this.dono = d;
    }

    public String getDono() {
        return this.dono;
    }

    public void setSaldo(float s) {
        this.saldo = s;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public void setStatus(boolean s) {
        this.status = s;
    }

    public boolean getStatus() {
        return this.status;
    }

}
