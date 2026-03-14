/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aula05;

public class Aula05 {

    public static void main(String[] args) {
        
       
        Banco b1 = new Banco();
        
        b1.setNumConta(1234);
        b1.setDono ("Davi");
        b1.abrirConta("Corrente");
        b1.depositar(100);
        b1.estadoAtual();
       
        
        
        Banco b2 = new Banco();
        b2.setNumConta(1237);
        b2.setDono ("Sarah");
        b2.abrirConta("Poupanca");
        b2.depositar(500);
        b2.sacar(100);
        b2.estadoAtual();
        
        
        
        Banco b3 = new Banco();
        b3.setNumConta(1111);
        b3.abrirConta("Corrente");
        b3.setDono("Evelyn");
        b3.sacar(100);
        b3.estadoAtual();
             
       
    }
}
